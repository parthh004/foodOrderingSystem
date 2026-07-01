package com.foodOrderingApplication.service;

import com.foodOrderingApplication.entity.*;
import com.foodOrderingApplication.entity.enums.DeliveryAgentStatus;
import com.foodOrderingApplication.entity.enums.OrderStatus;
import com.foodOrderingApplication.entity.enums.PaymentMode;
import com.foodOrderingApplication.entity.enums.PaymentStatus;
import com.foodOrderingApplication.exception.orderException.OrderNotFoundException;
import com.foodOrderingApplication.exception.validationException.InvalidInputException;
import com.foodOrderingApplication.repository.CustomerRepository;
import com.foodOrderingApplication.repository.MenuRepository;
import com.foodOrderingApplication.repository.OrderRepository;
import com.foodOrderingApplication.repository.DeliveryPartnerRepository;

import java.util.List;
import java.util.Optional;

public class OrderService {
    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final DeliveryPartnerRepository deliveryPartnerRepository;
    private final MenuRepository menuRepository;
    private final DiscountService discountService;

    public OrderService(OrderRepository orderRepository, CustomerRepository customerRepository,
                        DeliveryPartnerRepository deliveryPartnerRepository, MenuRepository menuRepository,
                        DiscountService discountService) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.deliveryPartnerRepository = deliveryPartnerRepository;
        this.menuRepository = menuRepository;
        this.discountService = discountService;
    }

    public Order placeOrderWithCash(Customer customer, List<OrderItem> items, Discount discount) {
        // validate stock
        for (OrderItem item : items) {
            if (item.getFoodItem().getAvailableQuantity() < item.getQuantity()) {
                System.out.println(item.getFoodItem().getName() + " has insufficient stock.");
                return null;
            }
        }

        double total = computeTotal(items);
        double discountAmount = discountService.computeDiscountAmount(discount, total);

        Order order = OrderFactory.createCashOrder(customer, items, discount);

        postOrderProcessing(order, customer, items);
        System.out.println("Order placed successfully. Order #" + order.getId());
        return order;
    }

    public Order placeOrderWithUpi(Customer customer, List<OrderItem> items,
                                   Discount discount, String upiId, String upiPin) {
        // validate stock
        for (OrderItem item : items) {
            if (item.getFoodItem().getAvailableQuantity() < item.getQuantity()) {
                System.out.println(item.getFoodItem().getName() + " has insufficient stock.");
                return null;
            }
        }

        double total = computeTotal(items);
        double discountAmount = discountService.computeDiscountAmount(discount, total);

        Order order = OrderFactory.createUPIOrder(customer, items, discount, upiId, upiPin);

        // if payment failed don't save order
        if (order.getPaymentStatus() == PaymentStatus.FAILED) {
            System.out.println("Incorrect UPI PIN. Order cancelled.");
            return order;
        }

        postOrderProcessing(order, customer, items);
        System.out.println("Order placed successfully. Order #" + order.getId());
        return order;
    }


    private double computeTotal(List<OrderItem> items) {
        return items.stream()
                .mapToDouble(o -> o.getFoodItem().getBasePrice() * o.getQuantity())
                .sum();
    }

    private void postOrderProcessing(Order order, Customer customer, List<OrderItem> items) {
        // deduct stock
        for (OrderItem item : items) {
            item.getFoodItem().setAvailableQuantity(
                    item.getFoodItem().getAvailableQuantity() - item.getQuantity()
            );
        }
        menuRepository.update();

        // save order
        orderRepository.add(order);

        // update customer history
        customer.getOrderIds().add(order.getId());
        customerRepository.update();
    }

    public void acceptOrder(long orderId, DeliveryPartner partner) {
        Optional<Order> order = orderRepository.findById(orderId);
        if (order.isEmpty()) {
            System.out.println("Order not found.");
            return;
        }
        if (order.get().getOrderStatus() == OrderStatus.OUT_FOR_DELIVERY) {
            System.out.println("Order already taken.");
            return;
        }
        order.get().setAssignedPartner(partner);
//        order.get().setOrderStatus(OrderStatus.PREPARING);
        partner.setDeliveryAgentStatus(DeliveryAgentStatus.BUSY);
        partner.getDeliveryIds().add(orderId);

        orderRepository.update();
        deliveryPartnerRepository.update();
        System.out.println("Order #" + orderId + " accepted.");
    }

    public void updateOrderStatus(long orderId, OrderStatus status,
                                  DeliveryPartner partner) {
        Optional<Order> order = orderRepository.findById(orderId);
        if (order.isEmpty()) {
            System.out.println("Order not found.");
            return;
        }
        order.get().setOrderStatus(status);

        // if delivered — handle cash payment and free up partner
        if (status == OrderStatus.DELIVERED) {
            if (order.get().getPaymentMode() == PaymentMode.CASH) {
                order.get().setPaymentStatus(PaymentStatus.SUCCESS);
            }
            partner.setDeliveryAgentStatus(DeliveryAgentStatus.AVAILABLE);
            deliveryPartnerRepository.update();
        }

        orderRepository.update();
        System.out.println("Order #" + orderId + " status updated to: " + status);
    }

    public void updateOrderStatusByAdmin(long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException("Order not found."));

        OrderStatus current = order.getOrderStatus();

        OrderStatus next = switch (current) {
            case PLACED -> OrderStatus.PREPARING;
            case PREPARING -> OrderStatus.READY_FOR_PICKUP;
            default -> throw new InvalidInputException(
                    "Admin can only move PLACED→PREPARING or PREPARING→READY_FOR_PICKUP. " +
                            "Current status: " + current);
        };

        order.setOrderStatus(next);
        orderRepository.update();
    }

    public void updateOrderStatusByPartner(long orderId, DeliveryPartner partner) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException("Order not found."));

        if (order.getAssignedPartner() == null ||
                order.getAssignedPartner().getId() != partner.getId()) {
            throw new InvalidInputException("This order is not assigned to you.");
        }

        OrderStatus current = order.getOrderStatus();

        OrderStatus next = switch (current) {
            case READY_FOR_PICKUP -> OrderStatus.OUT_FOR_DELIVERY;
            case OUT_FOR_DELIVERY -> OrderStatus.DELIVERED;
            default -> throw new InvalidInputException(
                    "Partner can only move READY_FOR_PICKUP→OUT_FOR_DELIVERY or OUT_FOR_DELIVERY→DELIVERED. " +
                            "Current status: " + current);
        };

        order.setOrderStatus(next);

        if (next == OrderStatus.DELIVERED) {
            if (order.getPaymentMode() == PaymentMode.CASH) {
                order.setPaymentStatus(PaymentStatus.SUCCESS);
            }
            partner.setDeliveryAgentStatus(DeliveryAgentStatus.AVAILABLE);
            deliveryPartnerRepository.update();
        }

        orderRepository.update();
    }

    public void cancelOrderByCustomer(long orderId, Customer customer) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException("Order not found."));

        if (order.getCustomer().getId() != customer.getId()) {
            throw new InvalidInputException("This is not your order.");
        }
        if (order.getOrderStatus() != OrderStatus.PLACED) {
            throw new InvalidInputException("Order can only be cancelled before preparation starts.");
        }

        order.setOrderStatus(OrderStatus.CANCELLED);
        order.setPaymentStatus(PaymentStatus.FAILED);
        orderRepository.update();
    }

    public List<Order> getActiveOrders() {
        return orderRepository.getAll().stream()
                .filter(o -> o.getOrderStatus() != OrderStatus.DELIVERED
                        && o.getOrderStatus() != OrderStatus.CANCELLED)
                .toList();
    }

    public List<Order> getCustomerOrderHistory(Customer customer) {
        return orderRepository.findByCustomerId(customer.getId());
    }

    public List<Order> getAvailableOrders() {
        return orderRepository.findUnassignedOrders();
    }

    public List<Order> getPartnerDeliveries(DeliveryPartner partner) {
        return orderRepository.findByPartnerId(partner.getId());
    }
}
