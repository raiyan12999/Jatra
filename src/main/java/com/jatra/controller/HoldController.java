package com.jatra.controller;

import com.jatra.service.RateLimiter;
import com.jatra.service.SeatHoldService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/trips")
public class HoldController {

    private final SeatHoldService seatHoldService;
    private final RateLimiter rateLimiter;

    public HoldController(SeatHoldService seatHoldService, RateLimiter rateLimiter){
        this.seatHoldService = seatHoldService;
        this.rateLimiter = rateLimiter;
    }

    @PostMapping("/{tripId}/seats/{seat}/hold")
    public ResponseEntity<String> hold(@PathVariable Long tripId,
                                       @PathVariable String seat,
                                       @RequestParam String userId) {
        if (!rateLimiter.allow(userId)) {
            return ResponseEntity.status(429).body("Too many attempt. Please slow down");
        }

        if(!seatHoldService.tryHold(tripId, seat, userId)) {
            return ResponseEntity.status(409).body("Seat already held by someone");
        }
        return ResponseEntity.ok("Seat " + seat + " held for 5 minutes");
    }
}
