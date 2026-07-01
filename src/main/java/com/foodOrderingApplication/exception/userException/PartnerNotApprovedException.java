package com.foodOrderingApplication.exception.userException;

public class PartnerNotApprovedException extends RuntimeException {
    private final String status; // "PENDING" or "REJECTED"

    public PartnerNotApprovedException(String message, String status) {
        super(message);
        this.status = status;
    }

    public String getStatus() { return status; }
}