package com.jatra.repository;

import org.springframework.stereotype.Repository;

@Repository
public interface PaymentGateway {
    String createPayment(String bookingRef, int amount);
}
