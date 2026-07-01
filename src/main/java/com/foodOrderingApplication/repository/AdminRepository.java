package com.foodOrderingApplication.repository;

import com.foodOrderingApplication.entity.Admin;

import java.util.Optional;

public class AdminRepository extends BaseRepository<Admin> {
    private static final String FILE_PATH = "data/admins.dat";

    public AdminRepository() {
        super(FILE_PATH);
    }

    public Optional<Admin> findByEmail(String email) {
        return data.stream().filter(a -> a.getEmail().equals(email)).findFirst();
    }

    @Override
    public Optional<Admin> findById(Long id) {
        return data.stream().filter(a -> a.getId() == id).findFirst();
    }

    public Optional<Admin> findByPhone(String phoneNumber) {
        return data.stream().filter(a -> a.getPhoneNo().equals(phoneNumber)).findFirst();
    }

}
