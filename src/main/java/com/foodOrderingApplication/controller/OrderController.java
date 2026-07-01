package com.foodOrderingApplication.controller;

import com.foodOrderingApplication.entity.*;
import com.foodOrderingApplication.entity.enums.OrderStatus;
import com.foodOrderingApplication.service.OrderService;

import java.util.List;

public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    public Order placeOrderWithCash(Customer customer, List<OrderItem> items, Discount discount) {
        return orderService.placeOrderWithCash(customer, items, discount);
    }

    public Order placeOrderWithUpi(Customer customer, List<OrderItem> items,
                                   Discount discount, String upiId, String upiPin) {
        return orderService.placeOrderWithUpi(customer, items, discount, upiId, upiPin);
    }

    public void acceptOrder(long orderId, DeliveryPartner partner) {
        orderService.acceptOrder(orderId, partner);
    }

    public void updateOrderStatus(long orderId, OrderStatus status, DeliveryPartner partner) {
        orderService.updateOrderStatus(orderId, status, partner);
    }

    public void advanceOrderByAdmin(long orderId) {
        orderService.updateOrderStatusByAdmin(orderId);
    }

    public void advanceOrderByPartner(long orderId, DeliveryPartner partner) {
        orderService.updateOrderStatusByPartner(orderId, partner);
    }

    public void cancelOrder(long orderId, Customer customer) {
        orderService.cancelOrderByCustomer(orderId, customer);
    }

    public List<Order> getActiveOrders() {
        return orderService.getActiveOrders();
    }

    public List<Order> getCustomerOrderHistory(Customer customer) {
        return orderService.getCustomerOrderHistory(customer);
    }

    public List<Order> getAvailableOrders() {
        return orderService.getAvailableOrders();
    }

    public List<Order> getPartnerDeliveries(DeliveryPartner partner) {
        return orderService.getPartnerDeliveries(partner);
    }


}