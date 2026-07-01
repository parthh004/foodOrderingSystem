package com.foodOrderingApplication.controller;

import com.foodOrderingApplication.entity.*;
import com.foodOrderingApplication.exception.userException.UserNotFoundException;
import com.foodOrderingApplication.service.*;

public class AuthController {
    private final AuthService authService;
    private final CustomerService customerService;
    private final DeliveryPartnerService deliveryPartnerService;

    public AuthController(AuthService authService, CustomerService customerService,
                          DeliveryPartnerService deliveryPartnerService) {
        this.authService = authService;
        this.customerService = customerService;
        this.deliveryPartnerService = deliveryPartnerService;
    }

    public User login(String email, String password, int role) {
        return authService.login(email, password, role);
    }

    public Customer registerCustomer(String name, String email, String password, String phone,
                                     String upiId, String upiPin) {
        return customerService.registerCustomer(name, email, password, phone, upiId, upiPin);
    }

    public DeliveryPartner registerPartner(String name, String email, String password, String phone) {
        return deliveryPartnerService.registerPartner(name, email, password, phone);
    }

    public DeliveryPartner findPartnerByEmail(String email) {
        DeliveryPartner partner = deliveryPartnerService.findByEmail(email);
        if (partner == null) throw new UserNotFoundException("No Delivery partner exists with this email");
        return partner;
    }
}