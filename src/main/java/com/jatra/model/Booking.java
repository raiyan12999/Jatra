package com.jatra.model;

import com.jatra.BookingStatus;
import jakarta.persistence.*;

@Entity
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long tripId;
    private String seatNumber;
    private String userId;
    private int amount;

    @Enumerated(EnumType.STRING)
    private BookingStatus status = BookingStatus.PENDING;

    @Column(unique = true)
    private String paymentRef;


    protected Booking() {}

    public Booking(Long tripId, String seatNumber, String userId){
        this.tripId = tripId;
        this.seatNumber = seatNumber;
        this.userId = userId;
    }

    public Booking(Long tripId, String seatNumber, String userId, int amount, String paymentRef) {
        this.tripId = tripId;
        this.seatNumber = seatNumber;
        this.userId = userId;
        this.amount = amount;
        this.paymentRef = paymentRef;
    }

    public Long getId() { return id; }
    public Long getTripId() { return tripId; }
    public String getSeatNumber() { return seatNumber; }
    public String getUserId() { return userId; }
    public int getAmount() { return amount; }
    public BookingStatus getStatus() { return status; }
    public String getPaymentRef() { return paymentRef; }
}
