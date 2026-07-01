package com.foodOrderingApplication.repository;

import com.foodOrderingApplication.entity.Admin;
import com.foodOrderingApplication.entity.Customer;

import java.util.Optional;

public class CustomerRepository extends BaseRepository<Customer>{
    private static final String FILE_PATH = "data/customer.dat";
    public CustomerRepository() {
        super(FILE_PATH);
    }

    public Optional<Customer> findByEmail(String email) {
        return data.stream().filter(a -> ((Customer) a).getEmail().equals(email)).findFirst();
    }

    @Override
    public Optional<Customer> findById(Long id) {
        return data.stream().filter(a -> ((Customer) a).getId() == id).findFirst();
    }
}
