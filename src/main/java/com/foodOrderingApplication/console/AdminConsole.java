package com.foodOrderingApplication.console;

import com.foodOrderingApplication.controller.*;
import com.foodOrderingApplication.entity.*;
import com.foodOrderingApplication.entity.enums.FoodCategory;
//import com.foodOrderingApplication.exception.*;
import com.foodOrderingApplication.exception.orderException.DiscountNotFoundException;
import com.foodOrderingApplication.exception.orderException.FoodItemNotFoundException;
import com.foodOrderingApplication.exception.orderException.OrderNotFoundException;
import com.foodOrderingApplication.exception.userException.UserNotFoundException;
import com.foodOrderingApplication.exception.validationException.InvalidInputException;
import com.foodOrderingApplication.util.*;
import com.foodOrderingApplication.util.statistics.AdminStatistics;
import com.foodOrderingApplication.util.statistics.CustomerRevenue;
import com.foodOrderingApplication.util.statistics.PartnerRevenue;

import java.util.List;
import java.util.Scanner;

public class AdminConsole {
    private final Scanner scanner = new Scanner(System.in);
    private final AdminController adminController;
    private final MenuController menuController;
    private final OrderController orderController;
    private final DiscountController discountController;


    public AdminConsole(AdminController adminController, MenuController menuController,
                        DiscountController discountController, OrderController orderController) {
        this.adminController = adminController;
        this.menuController = menuController;
        this.discountController = discountController;
        this.orderController = orderController;
    }

    public void start(Admin admin) {
        System.out.println("\nWelcome, " + admin.getName() + " (Admin)");
        while (true) {
            printMainMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> partnerMenu();
                case "2" -> menuManagement();
                case "3" -> discountMenu();
                case "4" -> statisticsMenu();
                case "5" -> orderMenu();
                case "6" -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    // ── main menu ────────────────────────────────────────────────

    private void printMainMenu() {
        System.out.println("\n═══════════════════════════");
        System.out.println("       Admin Dashboard      ");
        System.out.println("═══════════════════════════");
        System.out.println("1. Partner Management");
        System.out.println("2. Menu Management");
        System.out.println("3. Discount Management");
        System.out.println("4. Statistics");
        System.out.println("5. Order Management");
        System.out.println("6. Logout");
        System.out.println("═══════════════════════════");
        System.out.print("Choice: ");
    }

    // ── partner management ───────────────────────────────────────

    private void partnerMenu() {
        while (true) {
            System.out.println("\n--- Partner Management ---");
            System.out.println("1. View pending requests");
            System.out.println("2. Approve partner");
            System.out.println("3. Reject partner");
            System.out.println("4. Change order Status");
            System.out.println("5. View all partners");
            System.out.println("6. View all customers");
            System.out.println("7. Back");
            System.out.print("Choice: ");

            switch (scanner.nextLine().trim()) {
                case "1" -> viewPendingPartners();
                case "2" -> approvePartner();
                case "3" -> rejectPartner();
                case "4" -> changeOrderStatus();
                case "5" -> viewAllPartners();
                case "6" -> viewAllCustomers();
                case "7" -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void viewPendingPartners() {
        List<DeliveryPartner> pending = adminController.getPendingPartners();
        if (pending.isEmpty()) {
            System.out.println("No pending requests.");
            return;
        }
        System.out.println("\n--- Pending Partner Requests ---");
        pending.forEach(p ->
                System.out.println(p.getId() + ". " + p.getName() +
                        " | " + p.getPhoneNo()));
    }

    private void approvePartner() {
        viewPendingPartners();
        System.out.print("Enter partner ID to approve: ");
        try {
            long id = Long.parseLong(scanner.nextLine().trim());
            adminController.approvePartner(id);
            System.out.println("Partner approved successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID.");
        } catch (UserNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private void rejectPartner() {
        viewPendingPartners();
        System.out.print("Enter partner ID to reject: ");
        try {
            long id = Long.parseLong(scanner.nextLine().trim());
            adminController.rejectPartner(id);
            System.out.println("Partner rejected.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID.");
        } catch (UserNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private void changeOrderStatus() {

    }

    private void viewAllPartners() {
        List<DeliveryPartner> partners = adminController.getAllPartners();
        if (partners.isEmpty()) {
            System.out.println("No partners registered.");
            return;
        }
        System.out.println("\n--- All Partners ---");
        partners.forEach(p ->
                System.out.println(p.getId() + ". " + p.getName() +
                        " | Registration: " + p.getRegistrationStatus() +
                        " | Availability: " + p.getDeliveryAgentStatus()));
    }

    private void viewAllCustomers() {
        List<Customer> customers = adminController.getAllCustomers();
        if (customers.isEmpty()) {
            System.out.println("No customers registered.");
            return;
        }
        System.out.println("\n--- All Customers ---");
        customers.forEach(c ->
                System.out.println(c.getId() + ". " + c.getName() +
                        " | " + c.getPhoneNo()));
    }

    // ── menu management ──────────────────────────────────────────

    private void menuManagement() {
        while (true) {
            System.out.println("\n--- Menu Management ---");
            System.out.println("1. View full menu");
            System.out.println("2. View by category");
            System.out.println("3. Add food item");
            System.out.println("4. Update food price");
            System.out.println("5. Update food quantity");
            System.out.println("6. Remove food item");
            System.out.println("7. Back");
            System.out.print("Choice: ");

            switch (scanner.nextLine().trim()) {
                case "1" -> viewMenu();
                case "2" -> viewByCategory();
                case "3" -> addFood();
                case "4" -> updateFoodPrice();
                case "5" -> updateFoodQuantity();
                case "6" -> removeFood();
                case "7" -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void viewMenu() {
        List<FoodItem> menu = menuController.getMenu();
        if (menu.isEmpty()) {
            System.out.println("Menu is empty.");
            return;
        }
        System.out.println("\n--- Full Menu ---");
        menu.forEach(f ->
                System.out.println(f.getId() + ". " + f.getName() +
                        " | " + f.getFoodCategory() +
                        " | ₹" + f.getBasePrice() +
                        " | Qty: " + f.getAvailableQuantity()));
    }

    private void viewByCategory() {
        System.out.println("\nSelect category:");
        FoodCategory category = selectCategory();
        if (category == null) return;
        List<FoodItem> foods = menuController.getByCategory(category);
        if (foods.isEmpty()) {
            System.out.println("No items in this category.");
            return;
        }
        foods.forEach(f ->
                System.out.println(f.getId() + ". " + f.getName() +
                        " | ₹" + f.getBasePrice() +
                        " | Qty: " + f.getAvailableQuantity()));
    }

    private void addFood() {
        System.out.print("Food name: ");
        String name = scanner.nextLine().trim();
        FoodCategory category = selectCategory();
        if (category == null) return;
        try {
            System.out.print("Price: ₹");
            double price = Double.parseDouble(scanner.nextLine().trim());
            System.out.print("Quantity: ");
            int quantity = Integer.parseInt(scanner.nextLine().trim());
            FoodItem food = menuController.addFood(name, category, price, quantity);
            System.out.println("Food added: " + food.getName() + " (ID: " + food.getId() + ")");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number entered.");
        } catch (InvalidInputException e) {
            System.out.println(e.getMessage());
        }
    }

    private void updateFoodPrice() {
        viewMenu();
        System.out.print("Food ID: ");
        try {
            long id = Long.parseLong(scanner.nextLine().trim());
            System.out.print("New price: ₹");
            double price = Double.parseDouble(scanner.nextLine().trim());
            menuController.updatePrice(id, price);
            System.out.println("Price updated.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
        } catch (FoodItemNotFoundException | InvalidInputException e) {
            System.out.println(e.getMessage());
        }
    }

    private void updateFoodQuantity() {
        viewMenu();
        System.out.print("Food ID: ");
        try {
            long id = Long.parseLong(scanner.nextLine().trim());
            System.out.print("New quantity: ");
            int quantity = Integer.parseInt(scanner.nextLine().trim());
            menuController.updateQuantity(id, quantity);
            System.out.println("Quantity updated.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
        } catch (FoodItemNotFoundException | InvalidInputException e) {
            System.out.println(e.getMessage());
        }
    }

    private void removeFood() {
        viewMenu();
        System.out.print("Food ID to remove: ");
        try {
            long id = Long.parseLong(scanner.nextLine().trim());
            menuController.removeFood(id);
            System.out.println("Food removed.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID.");
        } catch (FoodItemNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private FoodCategory selectCategory() {
        System.out.println("1. Starter");
        System.out.println("2. Main Course");
        System.out.println("3. Dessert");
        System.out.println("4. Beverages");
        System.out.println("5. Back");
        System.out.print("Choice: ");
        return switch (scanner.nextLine().trim()) {
            case "1" -> FoodCategory.STARTER;
            case "2" -> FoodCategory.MAIN_COURSE;
            case "3" -> FoodCategory.DESSERT;
            case "4" -> FoodCategory.BEVERAGES;
            default -> null;
        };
    }

    // ── discount management ──────────────────────────────────────

    private void discountMenu() {
        while (true) {
            System.out.println("\n--- Discount Management ---");
            System.out.println("1. View all discounts");
            System.out.println("2. Add discount");
            System.out.println("3. Remove discount");
            System.out.println("4. Back");
            System.out.print("Choice: ");

            switch (scanner.nextLine().trim()) {
                case "1" -> viewDiscounts();
                case "2" -> addDiscount();
                case "3" -> removeDiscount();
                case "4" -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void viewDiscounts() {
        List<Discount> discounts = discountController.getAllDiscounts();
        if (discounts.isEmpty()) {
            System.out.println("No discounts available.");
            return;
        }
        System.out.println("\n--- Discounts ---");
        discounts.forEach(d ->
                System.out.println(d.getId() + ". " + d.getName() +
                        " | Min: ₹" + d.getMinimumAmount() +
                        " | " + d.getDiscountPercentage() + "% off"));
    }

    private void addDiscount() {
        System.out.print("Discount name: ");
        String name = scanner.nextLine().trim();
        try {
            System.out.print("Minimum order amount: ₹");
            double minAmount = Double.parseDouble(scanner.nextLine().trim());
            System.out.print("Discount percentage: ");
            double percentage = Double.parseDouble(scanner.nextLine().trim());
            Discount discount = discountController.addDiscount(name, minAmount, percentage);
            System.out.println("Discount added: " + discount.getName());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
        } catch (InvalidInputException e) {
            System.out.println(e.getMessage());
        }
    }

    private void removeDiscount() {
        viewDiscounts();
        System.out.print("Discount ID to remove: ");
        try {
            long id = Long.parseLong(scanner.nextLine().trim());
            discountController.removeDiscount(id);
            System.out.println("Discount removed.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID.");
        } catch (DiscountNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    // ── statistics ───────────────────────────────────────────────

    private void statisticsMenu() {
        while (true) {
            System.out.println("\n--- Statistics ---");
            System.out.println("1. Overall statistics");
            System.out.println("2. Revenue by partner");
            System.out.println("3. Revenue by customer");
            System.out.println("4. Back");
            System.out.print("Choice: ");

            switch (scanner.nextLine().trim()) {
                case "1" -> viewStatistics();
                case "2" -> viewRevenueByPartner();
                case "3" -> viewRevenueByCustomer();
                case "4" -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void viewStatistics() {
        AdminStatistics stats = adminController.getStatistics();
        System.out.println("\n════════════════════════════");
        System.out.println("       Overall Statistics   ");
        System.out.println("════════════════════════════");
        System.out.println("Total orders    : " + stats.getTotalOrders());
        System.out.println("Delivered       : " + stats.getDeliveredOrders());
        System.out.println("Cancelled       : " + stats.getCancelledOrders());
        System.out.println("Total revenue   : ₹" + stats.getTotalRevenue());
        System.out.println("Total customers : " + stats.getTotalCustomers());
        System.out.println("Total partners  : " + stats.getTotalPartners());
        System.out.println("════════════════════════════");
    }

    private void viewRevenueByPartner() {
        List<PartnerRevenue> revenues = adminController.getRevenueByPartner();
        System.out.println("\n--- Revenue by Partner ---");
        if (revenues.isEmpty()) {
            System.out.println("No data available.");
            return;
        }
        revenues.forEach(r ->
                System.out.println(r.getPartnerName() + " : ₹" + r.getRevenue()));
    }

    private void viewRevenueByCustomer() {
        List<CustomerRevenue> revenues = adminController.getRevenueByCustomer();
        System.out.println("\n--- Revenue by Customer ---");
        if (revenues.isEmpty()) {
            System.out.println("No data available.");
            return;
        }
        revenues.forEach(r ->
                System.out.println(r.getCustomerName() + " : ₹" + r.getRevenue()));
    }

    private void orderMenu() {
        while (true) {
            System.out.println("\n--- Order Management ---");
            System.out.println("1. View all active orders");
            System.out.println("2. Advance order status");
            System.out.println("3. Back");
            System.out.print("Choice: ");

            switch (scanner.nextLine().trim()) {
                case "1" -> viewActiveOrders();
                case "2" -> advanceOrderStatus();
                case "3" -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void viewActiveOrders() {
        List<Order> orders = orderController.getActiveOrders();
        if (orders.isEmpty()) {
            System.out.println("No active orders.");
            return;
        }
        System.out.println("\n--- Active Orders ---");
        orders.forEach(o ->
                System.out.println("Order #" + o.getId() +
                        " | Customer: " + o.getCustomer().getName() +
                        " | Status: " + o.getOrderStatus() +
                        " | Assigned to : " + (String) ((o.getAssignedPartner() == null) ? "Non" : o.getAssignedPartner().getName()) +
                        " | ₹" + o.getFinalAmount()));
    }

    private void advanceOrderStatus() {
        viewActiveOrders();
        System.out.print("Enter order ID to advance: ");
        try {
            long id = Long.parseLong(scanner.nextLine().trim());
            orderController.advanceOrderByAdmin(id);
            System.out.println("Order status advanced.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID.");
        } catch (OrderNotFoundException | InvalidInputException e) {
            System.out.println(e.getMessage());
        }
    }

    // ── admin management ─────────────────────────────────────────
//
//    private void adminManagement() {
//        while (true) {
//            System.out.println("\n--- Admin Management ---");
//            System.out.println("1. View all admins");
//            System.out.println("2. Add new admin");
//            System.out.println("3. Back");
//            System.out.print("Choice: ");
//
//            switch (scanner.nextLine().trim()) {
//                case "1" -> viewAllAdmins();
//                case "2" -> addAdmin();
//                case "3" -> { return; }
//                default -> System.out.println("Invalid choice.");
//            }
//        }
//    }

//    private void viewAllAdmins() {
//        List<Admin> admins = adminController.getAllAdmins();
//        System.out.println("\n--- All Admins ---");
//        admins.forEach(a ->
//                System.out.println(a.getId() + ". " + a.getName() +
//                        " | " + a.getPhoneNo()));
//    }
//
//    private void addAdmin() {
//        System.out.print("Name: ");
//        String name = scanner.nextLine().trim();
//        System.out.print("Password: ");
//        String password = scanner.nextLine().trim();
//        System.out.print("Phone: ");
//        String phone = scanner.nextLine().trim();
//        try {
//            Admin newAdmin = adminController.addAdmin(name, password, phone);
//            System.out.println("Admin added: " + newAdmin.getName());
//        } catch (PhoneAlreadyExistsException e) {
//            System.out.println(e.getMessage());
//        }
//    }
}