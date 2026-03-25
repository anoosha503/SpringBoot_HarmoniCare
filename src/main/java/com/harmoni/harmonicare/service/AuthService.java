package com.harmoni.harmonicare.service;

import org.springframework.stereotype.Service;

@Service
public class AuthService {

    /**
     * Simple test authenticator. For now reads test credentials from environment
     * variables HARMONICARE_TEST_USER / HARMONICARE_TEST_PASS and falls back to
     * 'test' / 'password'.
     */
    public boolean authenticate(String username, String password) {
        String testUser = System.getenv("HARMONICARE_TEST_USER");
        String testPass = System.getenv("HARMONICARE_TEST_PASS");
        if (testUser == null) testUser = "test";
        if (testPass == null) testPass = "password";
        return testUser.equals(username) && testPass.equals(password);
    }

    /**
     * Generates a simple non-secure token string for testing. Replace with JWT or
     * other provider when upgrading.
     */
    public String generateToken(String username) {
        return "test-token:" + username + ":" + System.currentTimeMillis();
    }
}
