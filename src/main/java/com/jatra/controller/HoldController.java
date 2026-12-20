package com.jatra.controller;

import com.jatra.repository.TripRepository;
import com.jatra.service.CheckoutService;
import com.jatra.service.RateLimiter;
import com.jatra.service.SeatHoldService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/trips")
public class HoldController {

    private final SeatHoldService seatHoldService;
    private final RateLimiter rateLimiter;
    private final TripRepository tripRepository;
    private final CheckoutService checkoutService;

    public HoldController(SeatHoldService seatHoldService, RateLimiter rateLimiter, TripRepository tripRepository, CheckoutService checkoutService){
        this.seatHoldService = seatHoldService;
        this.rateLimiter = rateLimiter;
        this.tripRepository = tripRepository;
        this.checkoutService = checkoutService;
    }

    @PostMapping("/{tripId}/seats/{seat}/hold")
    public ResponseEntity<String> hold(@PathVariable Long tripId,
                                       @PathVariable String seat,
                                       @RequestParam String userId) {
        if (!rateLimiter.allow(userId)) {
            return ResponseEntity.status(429).body("Too many attempt. Please slow down");
        }

        if (!tripRepository.existsById(tripId)) {
            return ResponseEntity.status(404).body("No such trip");
        }

        if(!seatHoldService.tryHold(tripId, seat, userId)) {
            return ResponseEntity.status(409).body("Seat already held by someone");
        }
        String paymentUrl = checkoutService.startCheckout(tripId, seat, userId);
        return ResponseEntity.ok("Seat " + seat + " held for 5 minutes. Pay here: " + paymentUrl);
    }
}
