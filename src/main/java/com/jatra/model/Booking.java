package com.jatra.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long tripId;
    private String seatNumber;
    private String userId;

    protected Booking() {}

    public Booking(Long tripId, String seatNumber, String userId){
        this.tripId = tripId;
        this.seatNumber = seatNumber;
        this.userId = userId;
    }

    public Long getId(){
        return id;
    }

    public Long getTripId(){ return tripId; }
    public String getSeatNumber() {

        return seatNumber;
    }
    public String getUserId(){ return userId; }
}
