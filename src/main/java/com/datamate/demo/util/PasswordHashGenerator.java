package com.datamate.demo.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * Utility to generate BCrypt password hashes for testing.
 * Run this class to generate a hash for "password123".
 */
public class PasswordHashGenerator {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String rawPassword = "password123";
        
        // Generate hash
        String hash = encoder.encode(rawPassword);
        
        System.out.println("=== BCrypt Hash Generator ===");
        System.out.println("Raw Password: " + rawPassword);
        System.out.println("Generated Hash: " + hash);
        System.out.println();
        
        // Verify it works
        boolean matches = encoder.matches(rawPassword, hash);
        System.out.println("Verification: " + (matches ? "SUCCESS ✓" : "FAILED ✗"));
        System.out.println();
        
        // Test with the hash currently in the migration
        String currentHash = "$2a$10$N9qo8uLOickgx2ZMRZoMye/1IlVv7P7V7LYYqXfskUTfwc3qN7jOm";
        boolean currentMatches = encoder.matches(rawPassword, currentHash);
        System.out.println("Current hash in migration matches 'password123': " + currentMatches);
        
        // Try to find what password the current hash is for
        String[] testPasswords = {"password", "password123", "Password123", "PASSWORD123"};
        System.out.println("\nTesting current hash against common passwords:");
        for (String testPwd : testPasswords) {
            boolean testMatch = encoder.matches(testPwd, currentHash);
            System.out.println("  '" + testPwd + "': " + testMatch);
        }
    }
}
