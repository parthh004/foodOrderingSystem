package com.foodOrderingApplication.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Cart implements Serializable {
    private final List<OrderItem> cartItems;

    public Cart() {
        this.cartItems =new ArrayList<>();
    }

    public List<OrderItem> getCartItems() {
        return cartItems;
    }
}
