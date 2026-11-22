package com.jatra.controller;

import com.jatra.model.Trip;
import com.jatra.repository.TripRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/trips")
public class TripController {

    private final TripRepository tripRepository;

    public TripController (TripRepository tripRepository){
        this.tripRepository = tripRepository;
    }

    @GetMapping
    public List<Trip> allTrips(){
        return tripRepository.findAll();
    }

}
