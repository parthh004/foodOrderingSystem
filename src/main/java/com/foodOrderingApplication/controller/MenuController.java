package com.foodOrderingApplication.controller;

//import com.foodOrderingApplication.entity.Food;

import com.foodOrderingApplication.entity.FoodItem;
import com.foodOrderingApplication.entity.enums.FoodCategory;
import com.foodOrderingApplication.exception.orderException.FoodItemNotFoundException;
import com.foodOrderingApplication.exception.validationException.InvalidInputException;
import com.foodOrderingApplication.service.MenuService;

import java.util.List;

public class MenuController {
    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    public FoodItem addFood(String name, FoodCategory category, double price, int quantity) {
        FoodItem foodItem = null;
        try {
            foodItem = menuService.addFood(name, category, price, quantity);
        } catch (InvalidInputException e) {
            System.out.println(e.getMessage());
        }
        return foodItem;
    }

    public void removeFood(long id) {
        try {
            menuService.removeFood(id);
        } catch (FoodItemNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    public void updateQuantity(long id, int quantity) {
        try {
            menuService.updateQuantity(id, quantity);
        } catch (InvalidInputException | FoodItemNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    public void updatePrice(long id, double price) {
        menuService.updatePrice(id, price);
    }

    public List<FoodItem> getMenu() {
        return menuService.getMenu();
    }

    public List<FoodItem> getAvailableMenu() {
        return menuService.getAvailableMenu();
    }

    public List<FoodItem> getByCategory(FoodCategory category) {
        return menuService.getByCategory(category);
    }
}