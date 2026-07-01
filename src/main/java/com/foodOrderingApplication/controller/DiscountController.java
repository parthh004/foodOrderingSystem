package com.foodOrderingApplication.controller;

import com.foodOrderingApplication.entity.Discount;
import com.foodOrderingApplication.exception.validationException.InvalidInputException;
import com.foodOrderingApplication.service.DiscountService;

import java.util.List;

public class DiscountController {
    private final DiscountService discountService;

    public DiscountController(DiscountService discountService) {
        this.discountService = discountService;
    }

    public Discount addDiscount(String name, double minimumAmount, double percentage) {
        Discount discount = null;
        try {
            discount = discountService.addDiscount(name, minimumAmount, percentage);
        } catch (InvalidInputException e) {
            System.out.println(e.getMessage());
        }
        return discount;
    }

    public void removeDiscount(long id) {
        discountService.removeDiscount(id);
    }

    public List<Discount> getApplicableDiscounts(double orderTotal) {
        return discountService.getApplicableDiscounts(orderTotal);
    }

    public List<Discount> getAllDiscounts() {
        return discountService.getAllDiscounts();
    }
}