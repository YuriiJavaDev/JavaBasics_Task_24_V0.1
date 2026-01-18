package com.yurii.pavlenko;

/**
 * Task_24_App: Cinema Access Control System.
 * Demonstrates basic conditional logic using if-else statements
 * to validate user age for restricted content.
 */
public class Task_24_App {
    public static void main(String[] args) {
        // Initialize the visitor's age as per task requirements
        int visitorAge = 17;

        // Conditional logic to verify age requirements
        // If the age is less than 18, access is restricted
        if (visitorAge < 18) {
            System.out.println("Access denied!");
        } else {
            System.out.println("Welcome!");
        }
    }
}