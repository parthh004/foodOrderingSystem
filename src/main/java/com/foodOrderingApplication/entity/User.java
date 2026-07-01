package com.foodOrderingApplication.entity;

import com.foodOrderingApplication.util.PasswordUtil;

import java.io.Serializable;
import java.util.UUID;

public abstract class User implements Serializable, Identifiable {
    private static long counter = 1;

    private long id;
    private String name;
    private String password;
    private String phoneNo;
    private String email;

    protected <T extends User, B extends Builder<T, B>>User(Builder<T, B> builder) {
        this.id = counter++;
        this.name = builder.getName();
        this.password = builder.getPassword();
        this.phoneNo = builder.getPhoneNumber();
        this.email = builder.getEmail();
    }

    public abstract static class Builder<T extends User, B extends Builder<T, B>> implements Serializable{
        private String name;
        private String password;
        private String phoneNumber;
        private String email;

        protected abstract B self();
        public abstract T build();

        public B setEmail(String email) {
            this.email = email.toLowerCase().trim();
            return self();
        }

        public B setName(String name) {
            this.name = name;
            return self();
        }

        public B setPassword(String password) {
            this.password = PasswordUtil.hash(password);
            return self();
        }

        public B setPhoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return self();
        }

        public String getName() {
            return name;
        }

        public String getPassword() {
            return password;
        }

        public String getPhoneNumber() {
            return phoneNumber;
        }

        public String getEmail() {
            return email;
        }
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", password='" + password + '\'' +
                ", phoneNo='" + phoneNo + '\'' +
                '}';
    }


}


