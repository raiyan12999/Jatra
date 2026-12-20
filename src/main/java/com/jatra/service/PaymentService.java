package com.jatra.service;

import com.jatra.BookingStatus;
import com.jatra.model.Booking;
import com.jatra.repository.BookingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PaymentService {

    private final BookingRepository bookingRepository;
    private final SeatHoldService seatHoldService;

    public PaymentService(BookingRepository bookingRepository, SeatHoldService seatHoldService) {
        this.bookingRepository = bookingRepository;
        this.seatHoldService = seatHoldService;
    }

    @Transactional
    public boolean markPaid(String paymentRef) {
        int updated = bookingRepository.transition(paymentRef, BookingStatus.PENDING, BookingStatus.PAID);
        if (updated == 0) {
            System.out.println("IGNORED webhook for " + paymentRef + " (duplicate, unknown or expired)");
            return false;
        }
        Booking booking = bookingRepository.findByPaymentRef(paymentRef).orElseThrow();
        seatHoldService.makeParmanent(booking.getTripId(), booking.getSeatNumber());
        System.out.println("PAID: " + paymentRef + " seat " + booking.getSeatNumber());
        return true;
    }
}
