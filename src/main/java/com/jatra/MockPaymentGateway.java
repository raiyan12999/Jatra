package com.jatra;

import com.jatra.repository.PaymentGateway;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class MockPaymentGateway implements PaymentGateway {

    @Override
    public String createPayment(String bookingRef, int amount){
        return "http://localhost:8080/mock-gateway/pay/" + bookingRef;
    }
}
