package com.foodOrderingApplication.console;

import com.foodOrderingApplication.controller.AuthController;
import com.foodOrderingApplication.entity.*;
import com.foodOrderingApplication.entity.enums.AgentRegistrationStatus;
import com.foodOrderingApplication.exception.userException.EmailAlreadyExistsException;
import com.foodOrderingApplication.exception.userException.PartnerNotApprovedException;
import com.foodOrderingApplication.exception.validationException.InvalidCredentialsException;
import com.foodOrderingApplication.exception.validationException.InvalidInputException;
import com.foodOrderingApplication.util.Validator;

import java.util.Scanner;

public class MainConsole {
    private final Scanner scanner = new Scanner(System.in);
    private final AuthController authController;
    private final AdminConsole adminConsole;
    private final CustomerConsole customerConsole;
    private final PartnerConsole partnerConsole;
    private final PendingPartnerConsole pendingPartnerConsole;

    public MainConsole(AuthController authController, AdminConsole adminConsole,
                       CustomerConsole customerConsole, PartnerConsole partnerConsole,
                       PendingPartnerConsole pendingPartnerConsole) {
        this.authController = authController;
        this.adminConsole = adminConsole;
        this.customerConsole = customerConsole;
        this.partnerConsole = partnerConsole;
        this.pendingPartnerConsole = pendingPartnerConsole;
    }

    public void start() {
        System.out.println("\n=== Welcome to Food Ordering App ===");
        while (true) {
            printMainMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> handleLogin();
                case "2" -> handleRegisterCustomer();
                case "3" -> handleRegisterPartner();
                case "4" -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private void printMainMenu() {
        System.out.println("\n1. Login");
        System.out.println("2. Register as Customer");
        System.out.println("3. Register as Delivery Partner");
        System.out.println("4. Exit");
        System.out.print("Choice: ");
    }

    private void handleLogin() {
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        try {
            if (!Validator.validateEmail(email)) {
                throw new InvalidInputException("enter a valid Email");
            }
        } catch (InvalidInputException e) {
            System.out.println(e.getMessage());
        }
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();
        int role = 1;
        while (true) {
            System.out.println("select role: ");
            System.out.println("""
                    1. admin
                    2. customer
                    3. delivery partner
                    """);
            role = scanner.nextInt();
            if (role < 0 || role > 3) {
                System.out.println("select an valid option");
                continue;
            } else {
                break;
            }
        }
        try {
            User user = authController.login(email, password, role);
            routeToConsole(user);
        } catch (PartnerNotApprovedException e) {
            System.out.println("\n" + e.getMessage());
            if ("PENDING".equals(e.getStatus())) {
                DeliveryPartner partner = authController.findPartnerByEmail(email);
                pendingPartnerConsole.start(partner);
            }
        } catch (InvalidCredentialsException e) {
            System.out.println("\n" + e.getMessage());
        }
    }

    private void routeToConsole(User user) {
        if (user instanceof Admin admin) {
            adminConsole.start(admin);
        } else if (user instanceof Customer customer) {
            customerConsole.start(customer);
        } else if (user instanceof DeliveryPartner partner) {
            if (partner.getRegistrationStatus() == AgentRegistrationStatus.PENDING) {
                pendingPartnerConsole.start(partner);
            } else {
                partnerConsole.start(partner);
            }
        }
    }

    private void handleRegisterCustomer() {
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Email: ");
        String email = scanner.nextLine().trim().toLowerCase();
        while (!Validator.validateEmail(email)) {
            System.out.print("please enter correct Email: ");
            email = scanner.nextLine().trim().toLowerCase();
        }

        System.out.println("enter password of length 8");
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();
        while (!Validator.validatePassword(password)) {
            System.out.print("Please enter password of length 8");
            password = scanner.nextLine().trim();
        }

        System.out.println("enter phone number of length 10");
        System.out.print("Phone: ");
        String phone = scanner.nextLine().trim();
        while (!Validator.validatePhone(phone)) {
            System.out.print("Please enter password of length 8");
            phone = scanner.nextLine().trim();
        }

        System.out.println("enter UPI id like test@ybl");
        System.out.print("UPI ID: ");
        String upiId = scanner.nextLine().trim();
        while (!Validator.validateUpi(upiId)) {
            System.out.print("Enter valid upi id: ");
            upiId = scanner.nextLine().trim();
        }

        System.out.println("enter password of length 8");
        System.out.print("Set UPI PIN (4 digits): ");
        String upiPin = scanner.nextLine().trim();
        while (!Validator.validateUpiPin(upiPin)) {
            System.out.println("please enter pin of length 4");
            upiPin = scanner.nextLine().trim();
        }
        try {
            authController.registerCustomer(name, email, password, phone, upiId, upiPin);
            System.out.println("Registration successful. Please login.");
        } catch (EmailAlreadyExistsException | InvalidInputException e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleRegisterPartner() {
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim().toLowerCase();
        while (!Validator.validateEmail(email)) {
            System.out.print("please enter correct Email: ");
            email = scanner.nextLine().trim().toLowerCase();
        }

        System.out.println("enter password of length 8");
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();
        while (!Validator.validatePassword(password)) {
            System.out.print("Please enter password of length 8");
            password = scanner.nextLine().trim();
        }

        System.out.println("enter phone number of length 10");
        System.out.print("Phone: ");
        String phone = scanner.nextLine().trim();
        while (!Validator.validatePhone(phone)) {
            System.out.print("Please enter password of length 8");
            phone = scanner.nextLine().trim();
        }

        try {
            authController.registerPartner(name, email, password, phone);
            System.out.println("Registration submitted. Await admin approval.");
        } catch (EmailAlreadyExistsException | InvalidInputException e) {
            System.out.println(e.getMessage());
        }
    }
}