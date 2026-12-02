package com.jatra.service;

import com.jatra.model.Trip;
import com.jatra.repository.TripRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TripSearchService {

    private final TripRepository repo;

    public TripSearchService(TripRepository repo) {
        this.repo = repo;
    }

    @Cacheable(cacheNames = "search", key = "#from + ':' + #to")
    public List<Trip> search(String from, String to) {
        System.out.println("DB HIT: " + from + " -> " + to);
        return repo.findByOriginAndDestination(from, to);
    }
}
