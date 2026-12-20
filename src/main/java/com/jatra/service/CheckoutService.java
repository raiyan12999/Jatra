package com.jatra.service;

import com.jatra.repository.BookingRepository;
import com.jatra.repository.PaymentGateway;
import com.jatra.repository.TripRepository;
import org.springframework.stereotype.Service;

@Service
public class CheckoutService {

    private final TripRepository tripRepository;
    private final BookingRepository bookingRepository;
    private final PaymentGateway paymentGateway;

    public
}
