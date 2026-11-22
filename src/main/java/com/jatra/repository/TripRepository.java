package com.jatra.repository;

import com.jatra.model.Trip;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TripRepository  extends JpaRepository<Trip, Long> {
}
