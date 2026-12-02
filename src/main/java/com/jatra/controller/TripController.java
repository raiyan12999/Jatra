package com.jatra.controller;

import com.jatra.model.Trip;
import com.jatra.repository.TripRepository;
import com.jatra.service.TripSearchService;
import org.apache.kafka.shaded.org.apache.commons.net.imap.IMAPClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/trips")
public class TripController {

    private final TripRepository tripRepository;
    private final TripSearchService tripSearchService;

    public TripController(TripRepository tripRepository, TripSearchService tripSearchService){
        this.tripRepository = tripRepository;
        this.tripSearchService = tripSearchService;
    }
    @GetMapping
    public List<Trip> allTrips(){
        return tripRepository.findAll();
    }

    @GetMapping("/search")
    public List<Trip> search(@RequestParam String from, @RequestParam String to) {

        return tripSearchService.search(from, to);
    }

}
