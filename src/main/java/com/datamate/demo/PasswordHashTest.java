package com.datamate.demo;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordHashTest {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        
        String rawPassword = "password123";
        String storedHash = "$2a$10$N9qo8uLOickgx2ZMRZoMye/1IlVv7P7V7LYYqXfskUTfwc3qN7jOm";
        
        System.out.println("Testing password: " + rawPassword);
        System.out.println("Stored hash: " + storedHash);
        System.out.println("Match result: " + encoder.matches(rawPassword, storedHash));
        
        // Generate a new hash for comparison
        String newHash = encoder.encode(rawPassword);
        System.out.println("Newly generated hash: " + newHash);
        System.out.println("New hash matches: " + encoder.matches(rawPassword, newHash));
    }
}
