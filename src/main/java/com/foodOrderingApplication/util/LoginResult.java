package com.foodOrderingApplication.util;

import com.foodOrderingApplication.entity.User;

public class LoginResult {

    public enum Status {
        SUCCESS,
        INVALID_CREDENTIALS,
        PENDING_APPROVAL,
        REJECTED
    }

    private final Status status;
    private final User user; // null if not SUCCESS

    private LoginResult(Status status, User user) {
        this.status = status;
        this.user = user;
    }

    public static LoginResult success(User user) {
        return new LoginResult(Status.SUCCESS, user);
    }

    public static LoginResult invalidCredentials() {
        return new LoginResult(Status.INVALID_CREDENTIALS, null);
    }

    public static LoginResult pending(User user) {
        return new LoginResult(Status.PENDING_APPROVAL, user);
    }

    public static LoginResult rejected(User user) {
        return new LoginResult(Status.REJECTED, user);
    }

    public Status getStatus() { return status; }
    public User getUser() { return user; }
}