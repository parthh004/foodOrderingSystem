package com.foodOrderingApplication.util;

import com.foodOrderingApplication.entity.FoodItem;
import com.foodOrderingApplication.entity.enums.FoodCategory;

import java.util.ArrayList;
import java.util.List;

public class MenuData {
    public static List<FoodItem> loadData() {
        List<FoodItem> foodItems = new ArrayList<>();

        foodItems.add(new FoodItem("Spring Rolls", FoodCategory.STARTER, 120.0, 50));
        foodItems.add(new FoodItem("Garlic Bread", FoodCategory.STARTER, 100.0, 40));
        foodItems.add(new FoodItem("Paneer Tikka", FoodCategory.STARTER, 220.0, 30));
        foodItems.add(new FoodItem("French Fries", FoodCategory.STARTER, 140.0, 60));

        foodItems.add(new FoodItem("Veg Biryani", FoodCategory.MAIN_COURSE, 280.0, 35));
        foodItems.add(new FoodItem("Chicken Biryani", FoodCategory.MAIN_COURSE, 350.0, 25));
        foodItems.add(new FoodItem("Butter Chicken", FoodCategory.MAIN_COURSE, 420.0, 20));
        foodItems.add(new FoodItem("Paneer Butter Masala", FoodCategory.MAIN_COURSE, 320.0, 30));
        foodItems.add(new FoodItem("Dal Tadka", FoodCategory.MAIN_COURSE, 180.0, 40));
        foodItems.add(new FoodItem("Veg Fried Rice", FoodCategory.MAIN_COURSE, 240.0, 35));

        foodItems.add(new FoodItem("Gulab Jamun", FoodCategory.DESSERT, 90.0, 80));
        foodItems.add(new FoodItem("Ice Cream Sundae", FoodCategory.DESSERT, 150.0, 50));
        foodItems.add(new FoodItem("Brownie with Ice Cream", FoodCategory.DESSERT, 220.0, 25));
        foodItems.add(new FoodItem("Cheesecake", FoodCategory.DESSERT, 250.0, 20));

        foodItems.add(new FoodItem("Coca Cola", FoodCategory.BEVERAGES, 60.0, 100));
        foodItems.add(new FoodItem("Fresh Lime Soda", FoodCategory.BEVERAGES, 90.0, 70));
        foodItems.add(new FoodItem("Cold Coffee", FoodCategory.BEVERAGES, 180.0, 40));
        foodItems.add(new FoodItem("Mango Shake", FoodCategory.BEVERAGES, 160.0, 30));
        foodItems.add(new FoodItem("Masala Chai", FoodCategory.BEVERAGES, 50.0, 80));
        foodItems.add(new FoodItem("Orange Juice", FoodCategory.BEVERAGES, 120.0, 45));
        return foodItems;
    }
}
