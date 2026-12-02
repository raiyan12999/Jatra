package com.jatra.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
public class Trip implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String origin;
    private String destination;
    private LocalDateTime departure;
    private int price;
    private int totalSeats;

    protected Trip(){}

    public Trip(String origin, String destination, LocalDateTime departure, int price, int totalSeats){
        this.origin = origin;
        this.destination = destination;
        this.departure = departure;
        this.price = price;
        this.totalSeats = totalSeats;
    }

    public Long getId(){return id; }
    public String getOrigin(){return origin; }
    public String getDestination(){return destination; }
    public LocalDateTime getDeparture(){ return departure; }
    public int getPrice() { return price; }
    public int getTotalSeats() { return totalSeats; }

}
