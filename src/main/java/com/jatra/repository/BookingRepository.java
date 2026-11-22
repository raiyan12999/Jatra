package com.jatra.repository;

import com.jatra.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    boolean existsByTripIdAndSeatNumber(Long tripId, String seatNumber);
}
