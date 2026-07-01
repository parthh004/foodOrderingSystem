package com.foodOrderingApplication.console;

import com.foodOrderingApplication.controller.*;
import com.foodOrderingApplication.entity.*;
import com.foodOrderingApplication.entity.enums.DeliveryAgentStatus;
import com.foodOrderingApplication.entity.enums.OrderStatus;
import com.foodOrderingApplication.exception.orderException.OrderAlreadyAssignedException;
import com.foodOrderingApplication.exception.orderException.OrderNotFoundException;
import com.foodOrderingApplication.exception.validationException.InvalidInputException;

import java.util.List;
import java.util.Scanner;

public class PartnerConsole {
    private final Scanner scanner = new Scanner(System.in);
    private final OrderController orderController;
    private final PartnerController partnerController;

    public PartnerConsole(OrderController orderController, PartnerController partnerController) {
        this.orderController = orderController;
        this.partnerController = partnerController;
    }

    public void start(DeliveryPartner partner) {
        System.out.println("\nWelcome, " + partner.getName() + " (Delivery Partner)");
        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> viewAvailableOrders();
                case "2" -> acceptOrder(partner);
                case "3" -> advanceOrderStatus(partner);
                case "4" -> viewMyDeliveries(partner);
                case "5" -> toggleAvailability(partner);
                case "6" -> {
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n--- Delivery Partner Menu ---");
        System.out.println("1. View available orders");
        System.out.println("2. Accept an order");
        System.out.println("3. Update order status");
        System.out.println("4. View my deliveries");
        System.out.println("5. Toggle availability");
        System.out.println("6. Logout");
        System.out.print("Choice: ");
    }

    private void viewAvailableOrders() {
        List<Order> orders = orderController.getAvailableOrders();
        if (orders.isEmpty()) {
            System.out.println("No orders available right now.");
            return;
        }
        orders.forEach(o ->
                System.out.println("Order #" + o.getId() +
                        " | Items: " + o.getItems().size() +
                        " | Total: ₹" + o.getFinalAmount()));
    }

    private void acceptOrder(DeliveryPartner partner) {
        System.out.print("Enter order ID to accept: ");
        long id = Long.parseLong(scanner.nextLine().trim());
        try {
            orderController.acceptOrder(id, partner);
            System.out.println("Order #" + id + " accepted.");
        } catch (OrderNotFoundException | OrderAlreadyAssignedException e) {
            System.out.println(e.getMessage());
        }
    }

    private void advanceOrderStatus(DeliveryPartner partner) {
        viewMyDeliveries(partner);
        System.out.print("Enter order ID to advance: ");
        try {
            long id = Long.parseLong(scanner.nextLine().trim());
            orderController.advanceOrderByPartner(id, partner);
            System.out.println("Order status advanced.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID.");
        } catch (OrderNotFoundException | InvalidInputException e) {
            System.out.println(e.getMessage());
        }
    }

    private OrderStatus markDelivered(String choice) {
        return OrderStatus.DELIVERED;
    }

    private void viewMyDeliveries(DeliveryPartner partner) {
        List<Order> deliveries = orderController.getPartnerDeliveries(partner);
        if (deliveries.isEmpty()) {
            System.out.println("No deliveries yet.");
            return;
        }
        deliveries.forEach(o ->
                System.out.println("Order #" + o.getId() +
                        " | Status: " + o.getOrderStatus() +
                        " | ₹" + o.getFinalAmount()));
    }

    private void toggleAvailability(DeliveryPartner partner) {
        System.out.println("Current status: " + partner.getDeliveryAgentStatus());
        System.out.println("1. AVAILABLE  2. OFFLINE");
        System.out.print("Choice: ");
        String choice = scanner.nextLine().trim();
        DeliveryAgentStatus newStatus = choice.equals("1")
                ? DeliveryAgentStatus.AVAILABLE
                : DeliveryAgentStatus.OFFLINE;

        try {
            partnerController.updateAvailability(partner, newStatus);
            System.out.println("Availability updated to " + newStatus);
        } catch (InvalidInputException e) {
            System.out.println(e.getMessage());
        }
    }
}