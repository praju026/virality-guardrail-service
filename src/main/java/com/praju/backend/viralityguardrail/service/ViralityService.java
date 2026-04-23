package com.praju.backend.viralityguardrail.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ViralityService {

    private final RedisTemplate<String,Object> redisTemplate;

    public void updateScore(Long postId,String type){
        String key="post:"+postId+":virality_score";
        int value = switch(type){
            case "LIKE" ->20;
            case "COMMENT" ->50;
            case "BOT_REPLY" ->1;
            default -> 0;
        };
        redisTemplate.opsForValue().increment(key,value);
    }
}
