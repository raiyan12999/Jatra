package com.jatra.repository;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Repository;


public interface PaymentGateway {
    String createPayment(String bookingRef, int amount);
}
