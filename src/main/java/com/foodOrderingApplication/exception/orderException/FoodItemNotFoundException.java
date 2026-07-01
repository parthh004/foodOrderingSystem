package com.foodOrderingApplication.exception.orderException;

public class FoodItemNotFoundException extends RuntimeException{
    public FoodItemNotFoundException(String message) {
        super(message);
    }

}
