package com.foodOrderingApplication.repository;

import com.foodOrderingApplication.entity.FoodItem;
import com.foodOrderingApplication.entity.enums.FoodCategory;

import java.util.List;
import java.util.Optional;

public class MenuRepository extends BaseRepository<FoodItem> {
    private static final String FILE_PATH = "data/menu.dat";

    public MenuRepository() {
        super(FILE_PATH);
    }

    @Override
    public Optional<FoodItem> findById(Long id) {
        return data.stream().filter(f -> f.getId() == id).findFirst();
    }

    @Override
    public List<FoodItem> getAll() {
        return data;
    }

    public List<FoodItem> findAvailable() {
        return data.stream().filter(foodItem -> foodItem.getAvailableQuantity()>0).toList();
    }

    public List<FoodItem> findByCategory(FoodCategory category) {
        return data.stream().filter(foodItem -> foodItem.getFoodCategory() == category).toList();
    }
}