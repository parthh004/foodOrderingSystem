package com.foodOrderingApplication.console;

import com.foodOrderingApplication.controller.*;
import com.foodOrderingApplication.entity.*;
import com.foodOrderingApplication.entity.enums.OrderStatus;
import com.foodOrderingApplication.exception.orderException.FoodItemNotFoundException;
import com.foodOrderingApplication.exception.orderException.InsufficientStockException;
import com.foodOrderingApplication.exception.orderException.OrderNotFoundException;
import com.foodOrderingApplication.exception.orderException.PaymentFailedException;
import com.foodOrderingApplication.exception.validationException.InvalidInputException;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class CustomerConsole {
    private final Scanner scanner = new Scanner(System.in);
    private final MenuController menuController;
    private final DiscountController discountController;
    private final OrderController orderController;

    public CustomerConsole(MenuController menuController, DiscountController discountController,
                           OrderController orderController) {
        this.menuController = menuController;
        this.discountController = discountController;
        this.orderController = orderController;
    }

    public void start(Customer customer) {
        System.out.println("\nWelcome, " + customer.getName());
        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> browseMenu();
                case "2" -> placeOrder(customer);
                case "3" -> viewOrderHistory(customer);
                case "4" -> {
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n--- Customer Menu ---");
        System.out.println("1. Browse menu");
        System.out.println("2. Place an order");
        System.out.println("3. View order history");
        System.out.println("4. Logout");
        System.out.print("Choice: ");
    }

    private void browseMenu() {
        List<FoodItem> available = menuController.getAvailableMenu();
        if (available.isEmpty()) {
            System.out.println("No items currently available.");
            return;
        }
        available.forEach(f ->
                System.out.println(f.getId() + ". " + f.getName() +
                        " | " + f.getFoodCategory() +
                        " | ₹" + f.getBasePrice() +
                        " | Available: " + f.getAvailableQuantity()));
    }

    private void placeOrder(Customer customer) {
        browseMenu();
        List<OrderItem> items = new ArrayList<>();

        while (true) {
            System.out.print("Enter food ID to add (0 to finish): ");
            long foodId = Long.parseLong(scanner.nextLine().trim());
            if (foodId == 0) break;

            System.out.print("Quantity: ");
            int qty = Integer.parseInt(scanner.nextLine().trim());
            try {
                if (qty <= 0 || qty >= 15) {
                    throw new InsufficientStockException("Invalid quantity ");
                }
            } catch (InsufficientStockException e) {
                System.out.println(e.getMessage());
                continue;
            }
            try {
                FoodItem food = menuController.getMenu().stream()
                        .filter(f -> f.getId() == foodId)
                        .findFirst()
                        .orElseThrow(() -> new FoodItemNotFoundException("Food not found."));
                items.add(new OrderItem(food, qty));
                System.out.println("Added to cart.");
            } catch (FoodItemNotFoundException e) {
                System.out.println(e.getMessage());
            }
        }

        if (items.isEmpty()) {
            System.out.println("No items selected. Order cancelled.");
            return;
        }

        double total = items.stream()
                .mapToDouble(i -> i.getFoodItem().getBasePrice() * i.getQuantity())
                .sum();
        System.out.println("Cart total: ₹" + total);

        List<Discount> applicable = discountController.getApplicableDiscounts(total);
        Discount chosenDiscount = null;
        if (!applicable.isEmpty()) {
            System.out.println("Applicable discounts:");
            applicable.forEach(d ->
                    System.out.println(d.getId() + ". " + d.getName() +
                            " - " + d.getDiscountPercentage() + "% off"));
            System.out.print("Enter discount ID (0 to skip): ");
            long discId = Long.parseLong(scanner.nextLine().trim());
            chosenDiscount = applicable.stream()
                    .filter(d -> d.getId() == discId)
                    .findFirst()
                    .orElse(null);
        }

        System.out.println("Payment mode: 1. UPI  2. CASH");
        System.out.print("Choice: ");
        String payChoice = scanner.nextLine().trim();

        try {
            Order order;
            if (payChoice.equals("1")) {
                System.out.print("Enter UPI Id: ");
                String upiId = scanner.nextLine().trim();

                System.out.print("Enter UPI PIN: ");
                String pin = scanner.nextLine().trim();
                order = orderController.placeOrderWithUpi(customer, items, chosenDiscount, upiId, pin);
            } else {
                order = orderController.placeOrderWithCash(customer, items, chosenDiscount);
            }
            if (order.getOrderStatus() == OrderStatus.PLACED) {
                System.out.println("Order placed successfully. Order #" + order.getId() +
                        " | Final amount: ₹" + order.getFinalAmount());
            }
        } catch (InsufficientStockException | PaymentFailedException e) {
            System.out.println(e.getMessage());
        }
    }

    private void viewOrderHistory(Customer customer) {
        List<Order> orders = orderController.getCustomerOrderHistory(customer);
        if (orders.isEmpty()) {
            System.out.println("No previous orders.");
            return;
        }
        orders.forEach(o ->
                System.out.println("Order #" + o.getId() +
                        " | Status: " + o.getOrderStatus() +
                        " | ₹" + o.getFinalAmount() +
                        (o.getOrderStatus() == OrderStatus.PLACED ? " [cancellable]" : "")));

        System.out.print("Enter order ID to cancel (0 to skip): ");
        try {
            long id = Long.parseLong(scanner.nextLine().trim());
            if (id != 0) {
                orderController.cancelOrder(id, customer);
                System.out.println("Order cancelled.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID.");
        } catch (OrderNotFoundException | InvalidInputException e) {
            System.out.println(e.getMessage());
        }
    }
}