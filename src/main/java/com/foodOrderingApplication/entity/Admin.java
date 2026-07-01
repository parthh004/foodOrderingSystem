package com.foodOrderingApplication.entity;

import com.foodOrderingApplication.util.PasswordUtil;

import java.io.Serializable;

public class Admin extends User implements Serializable {
    public Admin(Builder builder) {
        super(builder);
    }

    public static class Builder extends User.Builder<Admin, Builder> {
        @Override
        protected Builder self() {
            return this;
        }

        @Override
        public Admin build() {
            return new Admin(this);
        }
    }

}
