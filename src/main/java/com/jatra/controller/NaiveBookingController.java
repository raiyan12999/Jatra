package com.jatra.controller;

import com.jatra.model.Booking;
import com.jatra.repository.BookingRepository;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NaiveBookingController {

    private final BookingRepository bookingRepository;

    public NaiveBookingController (BookingRepository bookingRepository){
        this.bookingRepository = bookingRepository;
    }

    @PostMapping("/naive/trips/{tripId}/seats/{seat}/book")
    public String book(@PathVariable Long tripId,
                       @PathVariable String seat,
                       @RequestParam String userId) throws InterruptedException {
        if (bookingRepository.existsByTripIdAndSeatNumber(tripId, seat)) {
            return "TAKEN";
        }
        Thread.sleep(50);
        bookingRepository.save(new Booking(tripId, seat,userId));
        return "BOOKED";
    }
}
