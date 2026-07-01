package com.foodOrderingApplication.entity;

import com.foodOrderingApplication.entity.enums.OrderStatus;
import com.foodOrderingApplication.entity.enums.PaymentMode;
import com.foodOrderingApplication.entity.enums.PaymentStatus;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

public class Order implements Serializable, Identifiable {
    private static long counter = 1;

    private long id;
    private final Customer customer;
    private final List<OrderItem> items;
    private final LocalDateTime orderDate;
    private final PaymentMode paymentMode;
    private PaymentStatus paymentStatus;
    private OrderStatus orderStatus;
    private DeliveryPartner assignedPartner;
    private final Discount discount;
    private final double total;
    private final double discountAmount;
    private final double finalAmount;

    Order(Customer customer, List<OrderItem> items, PaymentMode paymentMode,
              Discount discount, double total, double discountAmount) {
        this.id = counter++;
        this.customer = customer;
        this.items = items;
        this.assignedPartner = null;
        this.paymentMode = paymentMode;
        this.orderDate = LocalDateTime.now();
        this.discount = discount;
        this.total = total;
        this.discountAmount = discountAmount;
        this.finalAmount = total - discountAmount;;
        this.orderStatus = OrderStatus.PLACED;
        this.paymentStatus = PaymentStatus.PENDING;
    }

    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    public void setAssignedPartner(DeliveryPartner assignedPartner) {
        this.assignedPartner = assignedPartner;
    }

    public long getId() {
        return id;
    }

    @Override
    public void setId(long id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public PaymentMode getPaymentMode() {
        return paymentMode;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public DeliveryPartner getAssignedPartner() {
        return assignedPartner;
    }

    public Discount getDiscount() {
        return discount;
    }

    public double getTotal() {
        return total;
    }

    public double getDiscountAmount() {
        return discountAmount;
    }

    public double getFinalAmount() {
        return finalAmount;
    }
}
