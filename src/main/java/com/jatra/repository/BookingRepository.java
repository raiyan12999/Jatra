package com.jatra.repository;

import com.jatra.BookingStatus;
import com.jatra.model.Booking;
import io.lettuce.core.dynamic.annotation.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    boolean existsByTripIdAndSeatNumber(Long tripId, String seatNumber);


    Optional<Booking> findByPaymentRef(String paymentRef);

    @Modifying
    @Query("update Booking b set b.status = :next where b.paymentRef = :ref and b.status = :expected")
    int transition(@Param("ref") String ref,
                   @Param("expected") BookingStatus expected,
                   @Param("next") BookingStatus next);
}
