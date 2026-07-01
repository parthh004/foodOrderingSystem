package com.foodOrderingApplication;

import com.foodOrderingApplication.console.*;
import com.foodOrderingApplication.controller.*;
import com.foodOrderingApplication.entity.Admin;
import com.foodOrderingApplication.entity.FoodItem;
import com.foodOrderingApplication.repository.*;
import com.foodOrderingApplication.service.*;
import com.foodOrderingApplication.util.MenuData;
import com.foodOrderingApplication.util.sync.SyncService;

import java.util.List;

public class Runner {
    public static void main(String[] args) {

        AdminRepository adminRepo = new AdminRepository();
        CustomerRepository customerRepo = new CustomerRepository();
        DeliveryPartnerRepository partnerRepo = new DeliveryPartnerRepository();
        OrderRepository orderRepo = new OrderRepository();
        MenuRepository menuRepo = new MenuRepository();
        DiscountRepository discountRepo = new DiscountRepository();

        adminRepo.reload();
        customerRepo.reload();
        partnerRepo.reload();
        orderRepo.reload();
        menuRepo.reload();
        discountRepo.reload();

//      java -classpath target\classes com.foodOrderingApplication.Runner

        if (adminRepo.getAll().isEmpty()) {
//           Admin defaultAdmin = new Admin("Admin", PasswordUtil.hash("admin123"), "9999999999");
            Admin defaultAdmin = new Admin.Builder()
                    .setName("Admin")
                    .setEmail("admin@email.com")
                    .setPassword("admin123")
                    .setPhoneNumber("999999999")
                    .build();
            adminRepo.add(defaultAdmin);
            System.out.println("Default admin created — Phone: 9999999999 | Password: admin123");
        }

        if (menuRepo.getAll().isEmpty()) {
            for (FoodItem foodItem : MenuData.loadData()) {
                menuRepo.add(foodItem);
            }
        }

        AuthService authService = new AuthService(adminRepo, customerRepo, partnerRepo);
        CustomerService customerService = new CustomerService(customerRepo);
        DeliveryPartnerService partnerService = new DeliveryPartnerService(partnerRepo);
        MenuService menuService = new MenuService(menuRepo);
        DiscountService discountService = new DiscountService(discountRepo);
        OrderService orderService = new OrderService(orderRepo, customerRepo, partnerRepo,
                menuRepo, discountService);
        AdminService adminService = new AdminService(adminRepo, customerRepo, partnerRepo,
                menuRepo, discountRepo, orderRepo);

        AuthController authController = new AuthController(authService, customerService, partnerService);
        AdminController adminController = new AdminController(adminService);
        MenuController menuController = new MenuController(menuService);
        DiscountController discountController = new DiscountController(discountService);
        OrderController orderController = new OrderController(orderService);
        PartnerController partnerController = new PartnerController(partnerService);

        AdminConsole adminConsole = new AdminConsole(adminController, menuController, discountController, orderController);
        CustomerConsole customerConsole = new CustomerConsole(menuController, discountController, orderController);
        PartnerConsole partnerConsole = new PartnerConsole(orderController, partnerController);
        PendingPartnerConsole pendingPartnerConsole = new PendingPartnerConsole();

        MainConsole mainConsole = new MainConsole(authController, adminConsole, customerConsole,
                partnerConsole, pendingPartnerConsole);

        SyncService syncService = new SyncService(List.of(
                adminRepo, customerRepo, partnerRepo, orderRepo, menuRepo, discountRepo
        ));
        syncService.start();

        mainConsole.start();
    }
}