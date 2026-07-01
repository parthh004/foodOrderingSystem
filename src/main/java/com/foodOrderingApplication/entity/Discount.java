package com.foodOrderingApplication.entity;

import java.io.Serializable;

public class Discount implements Serializable, Identifiable {
    private static long counter = 1;
    private long id;
    private final String name;
    private final double minimumAmount;
    private final double discountPercentage;

    public Discount(String name, double minimumAmount, double discountPercentage) {
        this.id = counter++;
        this.name = name;
        this.minimumAmount = minimumAmount;
        this.discountPercentage = discountPercentage;
    }

    public String getName() {
        return name;
    }

    public double getMinimumAmount() {
        return minimumAmount;
    }

    public double getDiscountPercentage() {
        return discountPercentage;
    }

    @Override
    public long getId() {
        return id;
    }

    @Override
    public void setId(long id) {
        this.id = id;
    }
}
