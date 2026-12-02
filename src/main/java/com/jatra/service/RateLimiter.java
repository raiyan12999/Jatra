package com.jatra.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class RateLimiter {

    private final StringRedisTemplate redis;

    public RateLimiter(StringRedisTemplate redis){
        this.redis = redis;
    }

    public boolean allow(String userId){
        String key = "rate:" + userId;
        Long count = redis.opsForValue().increment(key);
        if(count != null && count == 1){
            redis.expire(key, Duration.ofSeconds(10));
        }
        return count != null && count <= 5;
    }
}
