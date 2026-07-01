package com.foodOrderingApplication.util;

public class Validator {
    private static final String EMAIL_REGEX = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$";
    private static final String PHONE_REGEX = "^\\d{10}$";
    private static final String UPI_PATTERN_REGEX = "^[a-zA-Z0-9.-]{3,256}@[a-zA-Z]{2,64}$";
    private static final String UPI_PIN_REGEX = "^\\d{4}$";
    private static final String PASSWORD_REGEX = "^.{8,}$";

    public static boolean validateEmail(String email) {
        return email.matches(EMAIL_REGEX);
    }

    public static boolean validatePhone(String phone) {
        return phone.matches(PHONE_REGEX);
    }

    public static boolean validatePassword(String password) {
        System.out.println(password.matches(PASSWORD_REGEX));
        return password.matches(PASSWORD_REGEX);
    }

    public static boolean validateUpi(String upi) {
        return upi.matches(UPI_PATTERN_REGEX);
    }

    public static boolean validateUpiPin(String upiPin) {
        return upiPin.matches(UPI_PIN_REGEX);
    }

}
