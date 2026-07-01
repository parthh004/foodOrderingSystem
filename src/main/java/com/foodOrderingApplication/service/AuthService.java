package com.foodOrderingApplication.service;

import com.foodOrderingApplication.entity.Admin;
import com.foodOrderingApplication.entity.Customer;
import com.foodOrderingApplication.entity.DeliveryPartner;
import com.foodOrderingApplication.entity.User;
import com.foodOrderingApplication.entity.enums.AgentRegistrationStatus;
import com.foodOrderingApplication.exception.validationException.InvalidCredentialsException;
import com.foodOrderingApplication.exception.userException.PartnerNotApprovedException;
import com.foodOrderingApplication.repository.AdminRepository;
import com.foodOrderingApplication.repository.CustomerRepository;
import com.foodOrderingApplication.repository.DeliveryPartnerRepository;
import com.foodOrderingApplication.util.PasswordUtil;

import java.util.Optional;

public class AuthService {
    private final AdminRepository adminRepository;
    private final CustomerRepository customerRepository;
    private final DeliveryPartnerRepository partnerRepository;

    public AuthService(AdminRepository adminRepository,
                       CustomerRepository customerRepository,
                       DeliveryPartnerRepository partnerRepository) {
        this.adminRepository = adminRepository;
        this.customerRepository = customerRepository;
        this.partnerRepository = partnerRepository;
    }

    public User login(String email, String password, int role) {
        switch (role) {
            case 1: {
                Optional<Admin> admin = adminRepository.findByEmail(email);
                if (admin.isPresent()) {
                    if (!PasswordUtil.verify(password, admin.get().getPassword()))
                        throw new InvalidCredentialsException("Invalid email or password.");
                    return admin.get();
                }
                break;
            }
            case 2: {
                Optional<Customer> customer = customerRepository.findByEmail(email);
                if (customer.isPresent()) {
                    if (!PasswordUtil.verify(password, customer.get().getPassword()))
                        throw new InvalidCredentialsException("Invalid email or password.");
                    return customer.get();
                }
            }
            case 3: {
                Optional<DeliveryPartner> partner = partnerRepository.findByEmail(email);
                if (partner.isPresent()) {
                    if (!PasswordUtil.verify(password, partner.get().getPassword()))
                        throw new InvalidCredentialsException("Invalid email or password.");

                    if (partner.get().getRegistrationStatus() == AgentRegistrationStatus.PENDING)
                        throw new PartnerNotApprovedException("Registration pending approval.", "PENDING");
                    if (partner.get().getRegistrationStatus() == AgentRegistrationStatus.REJECTED)
                        throw new PartnerNotApprovedException("Registration was rejected.", "REJECTED");

                    return partner.get();
                }
            }
        }
        throw new InvalidCredentialsException("Invalid email or password.");
    }
}
