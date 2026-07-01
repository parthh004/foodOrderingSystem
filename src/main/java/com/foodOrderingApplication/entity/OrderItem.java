package com.foodOrderingApplication.entity;

import java.io.Serializable;

public class OrderItem implements Serializable {
    private final FoodItem foodItem;
    private int quantity;

    public OrderItem(FoodItem foodItem, int quantity) {
        this.foodItem = foodItem;
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public FoodItem getFoodItem() {
        return foodItem;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

}
