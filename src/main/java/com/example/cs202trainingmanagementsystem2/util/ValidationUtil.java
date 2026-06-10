package com.example.cs202trainingmanagementsystem2.util;

/**
 * Utility class for input validation in the training management system.
 */
public class ValidationUtil {

    /**
     * Checks if a given string is not null and not empty.
     * @param value the string to check
     * @return true if not null and not blank, false otherwise
     */
    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    /**
     * Validates email format using a simple regex.
     * @param email the email to validate
     * @return true if email format is valid
     */
    public static boolean isValidEmail(String email) {
        if (email == null) return false;
        return email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");
    }

    /**
     * Validates that a phone number contains only digits and is 6-15 chars long.
     * @param phone the phone number to validate
     * @return true if valid
     */
    public static boolean isValidPhone(String phone) {
        if (phone == null) return false;
        return phone.matches("\\d{6,15}");
    }

    /**
     * Checks if training duration is a positive number.
     * @param duration training duration in minutes
     * @return true if duration is greater than 0
     */
    public static boolean isValidDuration(int duration) {
        return duration > 0;
    }

    /**
     * Checks if a password meets minimum length requirement.
     * @param password the password to check
     * @return true if password is at least 4 characters
     */
    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= 4;
    }

    /**
     * Checks if user role is either "admin" or "user".
     * @param role the role string
     * @return true if role is valid
     */
    public static boolean isValidRole(String role) {
        return "admin".equals(role) || "user".equals(role);
    }
}