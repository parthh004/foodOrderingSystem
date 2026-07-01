package com.foodOrderingApplication.entity;

import com.foodOrderingApplication.entity.enums.OrderStatus;
import com.foodOrderingApplication.entity.enums.PaymentMode;
import com.foodOrderingApplication.entity.enums.PaymentStatus;
import com.foodOrderingApplication.util.PasswordUtil;

import java.util.List;

public class OrderFactory {
    public static Order createCashOrder(Customer customer, List<OrderItem> items, Discount discount) {
        return buildOrder(customer, items, PaymentMode.CASH, discount);
    }

    public static Order createUPIOrder(Customer customer, List<OrderItem> items, Discount discount, String upiId, String enteredPin) {
        Order order = buildOrder(customer, items, PaymentMode.UPI, discount);

        if (customer.getUPIId().equals(upiId) && PasswordUtil.verify(enteredPin, customer.getUPIPin())) {
            order.setPaymentStatus(PaymentStatus.SUCCESS);
        } else {
            order.setPaymentStatus(PaymentStatus.FAILED);
            order.setOrderStatus(OrderStatus.CANCELLED);
        }

        return order;
    }

    private static Order buildOrder(Customer customer, List<OrderItem> items, PaymentMode paymentMode, Discount discount) {
        double total = items.stream()
                .mapToDouble(orderItem -> orderItem.getFoodItem().getBasePrice() * orderItem.getQuantity())
                .sum();
        double discountAmount = 0;
        if (discount != null) {
            discountAmount = total * (discount.getDiscountPercentage() / 100);
            if (discountAmount > discount.getMinimumAmount()) {
                discountAmount = discount.getMinimumAmount();
            }
        }

        return new Order(customer, items, paymentMode, discount, total, discountAmount);
    }
}
