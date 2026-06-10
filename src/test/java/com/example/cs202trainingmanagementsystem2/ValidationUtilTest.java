package com.example.cs202trainingmanagementsystem2;

import com.example.cs202trainingmanagementsystem2.util.ValidationUtil;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit tests for ValidationUtil class.
 */
public class ValidationUtilTest {

    // ---- TEST 1: isNotEmpty ----
    @Test
    void testIsNotEmpty_validString() {
        assertTrue(ValidationUtil.isNotEmpty("Andjela"));
    }

    @Test
    void testIsNotEmpty_nullString() {
        assertFalse(ValidationUtil.isNotEmpty(null));
    }

    @Test
    void testIsNotEmpty_blankString() {
        assertFalse(ValidationUtil.isNotEmpty("   "));
    }

    // ---- TEST 2: isValidEmail ----
    @Test
    void testIsValidEmail_validEmail() {
        assertTrue(ValidationUtil.isValidEmail("andjela@gmail.com"));
    }

    @Test
    void testIsValidEmail_missingAt() {
        assertFalse(ValidationUtil.isValidEmail("andjelagmail.com"));
    }

    @Test
    void testIsValidEmail_nullEmail() {
        assertFalse(ValidationUtil.isValidEmail(null));
    }

    // ---- TEST 3: isValidPhone ----
    @Test
    void testIsValidPhone_validPhone() {
        assertTrue(ValidationUtil.isValidPhone("0641234567"));
    }

    @Test
    void testIsValidPhone_tooShort() {
        assertFalse(ValidationUtil.isValidPhone("123"));
    }

    @Test
    void testIsValidPhone_withLetters() {
        assertFalse(ValidationUtil.isValidPhone("abc123"));
    }

    // ---- TEST 4: isValidDuration ----
    @Test
    void testIsValidDuration_positive() {
        assertTrue(ValidationUtil.isValidDuration(60));
    }

    @Test
    void testIsValidDuration_zero() {
        assertFalse(ValidationUtil.isValidDuration(0));
    }

    @Test
    void testIsValidDuration_negative() {
        assertFalse(ValidationUtil.isValidDuration(-10));
    }

    // ---- TEST 5: isValidPassword ----
    @Test
    void testIsValidPassword_validPassword() {
        assertTrue(ValidationUtil.isValidPassword("sifra123"));
    }

    @Test
    void testIsValidPassword_tooShort() {
        assertFalse(ValidationUtil.isValidPassword("abc"));
    }

    @Test
    void testIsValidPassword_null() {
        assertFalse(ValidationUtil.isValidPassword(null));
    }

    // ---- TEST 6: isValidRole ----
    @Test
    void testIsValidRole_admin() {
        assertTrue(ValidationUtil.isValidRole("admin"));
    }

    @Test
    void testIsValidRole_user() {
        assertTrue(ValidationUtil.isValidRole("user"));
    }

    @Test
    void testIsValidRole_invalid() {
        assertFalse(ValidationUtil.isValidRole("superadmin"));
    }
}