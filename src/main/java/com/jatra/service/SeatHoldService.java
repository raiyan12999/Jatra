package com.jatra.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class SeatHoldService {

    private final StringRedisTemplate redis;

    public SeatHoldService(StringRedisTemplate redis){
        this.redis = redis;
    }

    public boolean tryHold(Long tripId, String seat, String userId){
        String key = "hold:" + tripId + ":" + seat;
        Boolean won = redis.opsForValue().setIfAbsent(key, userId, Duration.ofMinutes(5));
        return Boolean.TRUE.equals(won);
    }

    public void release(Long tripId, String seat){
        redis.delete("hold:" + tripId + ":" + seat);
    }

    public void makeParmanent(Long tripId, String seat) {
        redis.persist("hold:" + tripId + ":" + seat);
    }
}
