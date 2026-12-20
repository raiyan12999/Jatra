package com.jatra.repository;

public interface PaymentGateway {
    String createPayment(String bookingRef, int amount);
}
