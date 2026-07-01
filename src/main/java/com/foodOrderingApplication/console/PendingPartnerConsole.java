package com.foodOrderingApplication.console;

import com.foodOrderingApplication.entity.DeliveryPartner;

import java.util.Scanner;

public class PendingPartnerConsole {
    private final Scanner scanner = new Scanner(System.in);

    public void start(DeliveryPartner partner) {
        while (true) {
            System.out.println("\n--- Pending Approval ---");
            System.out.println("1. Check registration status");
            System.out.println("2. Logout");
            System.out.print("Choice: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> System.out.println("Status: " + partner.getRegistrationStatus());
                case "2" -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}