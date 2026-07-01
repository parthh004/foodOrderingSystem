package com.foodOrderingApplication.service;

import com.foodOrderingApplication.entity.Discount;
import com.foodOrderingApplication.exception.validationException.InvalidInputException;
import com.foodOrderingApplication.repository.DiscountRepository;

import java.util.List;
import java.util.Optional;

public class DiscountService {
    private final DiscountRepository discountRepository;

    public DiscountService(DiscountRepository discountRepository) {
        this.discountRepository = discountRepository;
    }

    public Discount addDiscount(String name, double minimumAmount, double percentage) {
        if (percentage <= 0 || percentage > 100) {
            throw new InvalidInputException("Percentage must be between 1 and 100.");

        }
        if (minimumAmount < 0) {
            throw new InvalidInputException("Minimum amount cannot be negative.");
        }
        Discount discount = new Discount(name, minimumAmount, percentage);
        discountRepository.add(discount);
        System.out.println("Discount added: " + name);
        return discount;
    }

    public void removeDiscount(long id) {
        Optional<Discount> discount = discountRepository.findById(id);
        if (discount.isEmpty()) {
            System.out.println("Discount not found.");
            return;
        }
        discountRepository.remove(discount.get());
        System.out.println("Discount removed.");
    }

    public List<Discount> getApplicableDiscounts(double orderTotal) {
        return discountRepository.findApplicable(orderTotal);
    }

    public List<Discount> getAllDiscounts() {
        return discountRepository.getAll();
    }

    public double computeDiscountAmount(Discount discount, double total) {
        if (discount == null) return 0.0;
        if (total >= discount.getMinimumAmount()) {
            return total * (discount.getDiscountPercentage() / 100.0);
        }
        return 0.0;
    }
}
