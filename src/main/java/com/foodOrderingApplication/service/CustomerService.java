package com.foodOrderingApplication.service;

import com.foodOrderingApplication.entity.Customer;
import com.foodOrderingApplication.exception.userException.EmailAlreadyExistsException;
import com.foodOrderingApplication.repository.CustomerRepository;

import java.util.Optional;

public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer registerCustomer(String name, String email, String password, String phone,
                                     String upiId, String upiPin) {
        if (customerRepository.findByEmail(email).isPresent()) {
            throw new EmailAlreadyExistsException("email already registered.");
        }
        Customer customer = new Customer.Builder()
                .setName(name)
                .setEmail(email)
                .setPassword(password)
                .setUPIId(upiId)
                .setUPIPin(upiPin)
                .setCart()
                .setOrderHistory()
                .build();
        customerRepository.add(customer);
        return customer;
    }

    public Optional<Customer> findByEmail(String email) {
        return customerRepository.findByEmail(email);
    }
}
