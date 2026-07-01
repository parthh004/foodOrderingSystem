package com.foodOrderingApplication.controller;

import com.foodOrderingApplication.entity.*;
import com.foodOrderingApplication.service.*;
import com.foodOrderingApplication.util.statistics.AdminStatistics;
import com.foodOrderingApplication.util.statistics.CustomerRevenue;
import com.foodOrderingApplication.util.statistics.PartnerRevenue;

import java.util.List;

public class AdminController {
    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    public List<DeliveryPartner> getPendingPartners() {
        return adminService.getPendingPartners();
    }

    public List<DeliveryPartner> getAllPartners() {
        return adminService.getAllPartners();
    }

    public void approvePartner(long partnerId) {
        adminService.approvePartner(partnerId);
    }

    public void rejectPartner(long partnerId) {
        adminService.rejectPartner(partnerId);
    }

    public List<Customer> getAllCustomers() {
        return adminService.getAllCustomers();
    }

    public Admin addAdmin(String name, String password, String phone, String email) {
        return adminService.addAdmin(name, password, phone, email);
    }

    public List<Admin> getAllAdmins() {
        return adminService.getAllAdmins();
    }

    public AdminStatistics getStatistics() {
        return adminService.getStatistics();
    }

    public List<PartnerRevenue> getRevenueByPartner() {
        return adminService.getRevenueByPartner();
    }

    public List<CustomerRevenue> getRevenueByCustomer() {
        return adminService.getRevenueByCustomer();
    }
}
