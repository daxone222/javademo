package org.example.frontend.utils;

public enum ErrorMessages {
    // Login Errors
    USERNAME_REQUIRED("Epic sadface: Username is required"),
    USERNAME_PASSWORD_MISMATCH("Epic sadface: Username and password do not match any user in this service"),
    LOCKED_OUT_USER("Epic sadface: Sorry, this user has been locked out.");

    private final String message;

    ErrorMessages(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return message;
    }
}
