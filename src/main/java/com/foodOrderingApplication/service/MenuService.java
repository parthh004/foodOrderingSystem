package com.foodOrderingApplication.service;

import com.foodOrderingApplication.entity.FoodItem;
import com.foodOrderingApplication.entity.enums.FoodCategory;
import com.foodOrderingApplication.exception.orderException.FoodItemNotFoundException;
import com.foodOrderingApplication.exception.validationException.InvalidInputException;
import com.foodOrderingApplication.repository.MenuRepository;

import java.util.List;
import java.util.Optional;

public class MenuService {
    private final MenuRepository menuRepository;

    public MenuService(MenuRepository menuRepository) {
        this.menuRepository = menuRepository;
    }

    public FoodItem addFood(String name, FoodCategory category, double price, int quantity) {
        if (name == null || name.isBlank()) {
            throw new InvalidInputException("Food name cannot be empty.");
        }
        if (price <= 0) {
            throw new InvalidInputException("Price must be greater than 0.");
        }
        if (quantity < 0) {
            throw new InvalidInputException("Quantity cannot be negative.");
        }
        FoodItem food = new FoodItem(name, category, price, quantity);
        menuRepository.add(food);
        System.out.println("Food added: " + food.getName());
        return food;
    }

    public void removeFood(long id) {
        Optional<FoodItem> food = menuRepository.findById(id);
        if (food.isEmpty()) {
           throw new FoodItemNotFoundException("Food not found");
        }
        menuRepository.remove(food.get());
        System.out.println("Food removed: " + food.get().getName());
    }

    public void updateQuantity(long id, int quantity) {
        Optional<FoodItem> food = menuRepository.findById(id);
        if (food.isEmpty()) {
            throw new FoodItemNotFoundException("Food item not found");
        }
        if (quantity < 0) {
            throw new InvalidInputException("Quantity cannot be negative.");
        }
        food.get().setQuantity(quantity);
        menuRepository.update();
        System.out.println("Quantity updated.");
    }

    public void updatePrice(long id, double price) {
        Optional<FoodItem> food = menuRepository.findById(id);
        if (food.isEmpty()) {
            System.out.println("Food not found.");
            return;
        }
        if (price <= 0) {
            System.out.println("Price must be greater than 0.");
            return;
        }
        food.get().setBasePrice(price);
        menuRepository.update();
        System.out.println("Price updated.");
    }

    public List<FoodItem> getMenu() {
        return menuRepository.getAll();
    }

    public List<FoodItem> getAvailableMenu() {
        return menuRepository.findAvailable();
    }

    public List<FoodItem> getByCategory(FoodCategory category) {
        return menuRepository.findByCategory(category);
    }

}
