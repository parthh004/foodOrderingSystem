package com.foodOrderingApplication.entity;

import com.foodOrderingApplication.entity.enums.FoodCategory;

import java.io.Serializable;

public class FoodItem implements Serializable, Identifiable {
    private static long counter = 1;

    private long id;
    private String name;
    private FoodCategory foodCategory;
    private double basePrice;
    private int quantity;

    public FoodItem(String name, FoodCategory foodCategory, double basePrice, int quantity) {
        this.id = counter++;
        this.name = name;
        this.foodCategory = foodCategory;
        this.basePrice = basePrice;
        this.quantity = quantity;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public FoodCategory getFoodCategory() {
        return foodCategory;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getAvailableQuantity() {
        return quantity;
    }

    @Override
    public void setId(long id) {
        this.id = id;
    }

    public void setAvailableQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
