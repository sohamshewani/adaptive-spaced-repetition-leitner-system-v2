package com.company.system.service;

public class ErrorHandlingService {
    public static void handleException(Exception e) {
        System.err.println("Error: " + e.getMessage());
    }
}