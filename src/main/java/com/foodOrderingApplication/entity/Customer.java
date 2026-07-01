package com.foodOrderingApplication.entity;

import com.foodOrderingApplication.util.PasswordUtil;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Customer extends User implements Serializable {
    private String UPIId;
    private String UPIPin;
    private final List<Long> orderHistory;
    private final Cart cart;

    public Customer(Builder builder) {
        super(builder);
        this.UPIId = builder.getUPIId();
        this.UPIPin = builder.getUPIPin();
        this.orderHistory = builder.getOrderHistory();
        this.cart = builder.getCart();
    }

    public static class Builder extends User.Builder<Customer, Customer.Builder> {
        private String UPIId;
        private String UPIPin;
        private List<Long> orderHistory;
        private Cart cart;

        public Builder setOrderHistory() {
            this.orderHistory = new ArrayList<>();
            return this;
        }

        public Builder setUPIPin(String UPIPin) {
            this.UPIPin = PasswordUtil.hash(UPIPin);
            return this;
        }

        public Builder setUPIId(String UPIId) {
            this.UPIId = UPIId;
            return this;
        }

        public Builder setCart() {
            this.cart = new Cart();
            return this;
        }

        public Cart getCart() {
            return cart;
        }

        public String getUPIPin() {
            return UPIPin;
        }

        public String getUPIId() {
            return UPIId;
        }

        @Override
        protected Customer.Builder self() {
            return this;
        }

        @Override
        public Customer build() {
            return new Customer(this);
        }

        public List<Long> getOrderHistory() {
            return orderHistory;
        }
    }

    public String getUPIId() {
        return UPIId;
    }

    public Cart getCart() {
        return cart;
    }

    public List<Long> getOrderHistory() {
        return orderHistory;
    }

    public List<Long> getOrderIds() {
        return orderHistory;
    }

    public String getUPIPin() {
        return UPIPin;
    }
}
