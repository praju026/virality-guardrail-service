package com.praju.backend.viralityguardrail.service;

import lombok.AllArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.concurrent.TimeUnit;

@AllArgsConstructor
@Service
public class GuardrailService {

    private final RedisTemplate<String,Object> redisTemplate;

    public void horizontalCap(Long postId){
        String key ="post:"+postId+":bot_count";
        Long count = redisTemplate.opsForValue().increment(key);
        if(count>100){
            redisTemplate.opsForValue().decrement(key);
            throw new ResponseStatusException(HttpStatus.TOO_MANY_REQUESTS);
        }
    }

    public void verticalCap(int depth){
        if (depth>20){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Max depth reached");
        }
    }

    public void checkCooldown(Long botId, Long userId) {
        String key = "cooldown:bot_" + botId + ":human_" + userId;

        Boolean exists = redisTemplate.hasKey(key);

        if (Boolean.TRUE.equals(exists)) {
            throw new ResponseStatusException(HttpStatus.TOO_MANY_REQUESTS,"Bot cooldown active for this user");
        }

        redisTemplate.opsForValue()
                .set(key, "1", 10, TimeUnit.MINUTES);
    }
}
