package com.foodOrderingApplication.service;

import com.foodOrderingApplication.entity.Admin;
import com.foodOrderingApplication.entity.Customer;
import com.foodOrderingApplication.entity.DeliveryPartner;
import com.foodOrderingApplication.entity.Order;
import com.foodOrderingApplication.entity.enums.AgentRegistrationStatus;
import com.foodOrderingApplication.entity.enums.OrderStatus;
import com.foodOrderingApplication.entity.enums.PaymentStatus;
import com.foodOrderingApplication.exception.userException.EmailAlreadyExistsException;
import com.foodOrderingApplication.exception.userException.UserNotFoundException;
import com.foodOrderingApplication.repository.*;
import com.foodOrderingApplication.util.PasswordUtil;
import com.foodOrderingApplication.util.statistics.AdminStatistics;
import com.foodOrderingApplication.util.statistics.CustomerRevenue;
import com.foodOrderingApplication.util.statistics.PartnerRevenue;

import java.util.List;

public class AdminService {
    private final AdminRepository adminRepository;
    private final CustomerRepository customerRepository;
    private final DeliveryPartnerRepository deliveryPartnerRepository;
    private final MenuRepository menuRepository;
    private final DiscountRepository discountRepository;
    private final OrderRepository orderRepository;

    public AdminService(AdminRepository adminRepository, CustomerRepository customerRepository,
                        DeliveryPartnerRepository deliveryPartnerRepository, MenuRepository menuRepository,
                        DiscountRepository discountRepository, OrderRepository orderRepository) {
        this.adminRepository = adminRepository;
        this.customerRepository = customerRepository;
        this.deliveryPartnerRepository = deliveryPartnerRepository;
        this.menuRepository = menuRepository;
        this.discountRepository = discountRepository;
        this.orderRepository = orderRepository;
    }

    public List<DeliveryPartner> getPendingPartners() {
        return deliveryPartnerRepository.findPending();
    }

    public List<DeliveryPartner> getAllPartners() {
        return deliveryPartnerRepository.getAll();
    }

    public void approvePartner(long partnerId) {
        deliveryPartnerRepository.findById(partnerId).ifPresentOrElse(partner -> {
            partner.setAgentRegistrationStatus(AgentRegistrationStatus.APPROVED);
            deliveryPartnerRepository.update();
            System.out.println("Partner approved: " + partner.getName());
        }, () -> {
            throw new UserNotFoundException("Partner not found");
        });
    }

    public void rejectPartner(long partnerId) {
        deliveryPartnerRepository.findById(partnerId).ifPresentOrElse(partner -> {
            partner.setAgentRegistrationStatus(AgentRegistrationStatus.REJECTED);
            deliveryPartnerRepository.update();
            System.out.println("Partner Rejected: " + partner.getName());
        }, () -> {
            throw new UserNotFoundException("Partner not found");
        });
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.getAll();
    }

    public Admin addAdmin(String name, String password, String phone, String email) {
        if (adminRepository.findByPhone(email).isPresent()) {
            throw new EmailAlreadyExistsException("User with this email already exist");
        }
        Admin admin = new Admin.Builder()
                .setName(name)
                .setPassword(PasswordUtil.hash(password))
                .setPhoneNumber(phone)
                .setEmail(email)
                .build();
        adminRepository.add(admin);
        System.out.println("Admin added: " + name);
        return admin;
    }

    public List<Admin> getAllAdmins() {
        return adminRepository.getAll();
    }

    public AdminStatistics getStatistics() {
        List<Order> orders = orderRepository.getAll();
        double totalRevenue = orders.stream()
                .filter(o -> o.getPaymentStatus() == PaymentStatus.SUCCESS)
                .mapToDouble(Order::getFinalAmount)
                .sum();
        long delivered = orders.stream().filter(o -> o.getOrderStatus() == OrderStatus.DELIVERED).count();
        long cancelled = orders.stream().filter(o -> o.getOrderStatus() == OrderStatus.CANCELLED).count();

        return new AdminStatistics(orders.size(), delivered, cancelled, totalRevenue,
                customerRepository.getAll().size(), deliveryPartnerRepository.getAll().size());
    }

    public List<PartnerRevenue> getRevenueByPartner() {
        return deliveryPartnerRepository.findApproved().stream()
                .map(p -> new PartnerRevenue(p.getName(),
                        orderRepository.findByPartnerId(p.getId()).stream()
                                .filter(o -> o.getOrderStatus() == OrderStatus.DELIVERED)
                                .mapToDouble(Order::getFinalAmount)
                                .sum()))
                .toList();
    }

    public List<CustomerRevenue> getRevenueByCustomer() {
        return customerRepository.getAll().stream()
                .map(c -> new CustomerRevenue(c.getName(),
                        orderRepository.findByCustomerId(c.getId()).stream()
                                .filter(o -> o.getPaymentStatus() == PaymentStatus.SUCCESS)
                                .mapToDouble(Order::getFinalAmount)
                                .sum()))
                .toList();
    }
}
