package com.jatra.service;

import com.jatra.model.Booking;
import com.jatra.model.Trip;
import com.jatra.repository.BookingRepository;
import com.jatra.repository.PaymentGateway;
import com.jatra.repository.TripRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CheckoutService {

    private final TripRepository tripRepository;
    private final BookingRepository bookingRepository;
    private final PaymentGateway paymentGateway;

    public CheckoutService(TripRepository tripRepository,
                           BookingRepository bookingRepository,
                           PaymentGateway paymentGateway) {
        this.tripRepository = tripRepository;
        this.bookingRepository = bookingRepository;
        this.paymentGateway = paymentGateway;
    }

    public String startCheckout(Long tripId, String seat, String userId) {
        Trip trip = tripRepository.findById(tripId).orElseThrow();
        String ref = "BK-" + UUID.randomUUID();
        bookingRepository.save(new Booking(tripId, seat, userId, trip.getPrice(),ref));
        return paymentGateway.createPayment(ref,trip.getPrice());
    }
}
