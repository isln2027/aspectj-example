package org.example.service;

public class Service {
    public void placeOrder(String orderId) {
        System.out.println("Placing order: " + orderId);
        processPayment(orderId);
    }

    public void processPayment(String orderId) {
        System.out.println("Processing payment for order: " + orderId);
    }
}
