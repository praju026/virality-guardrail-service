package com.praju.backend.viralityguardrail.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final RedisTemplate<String, Object> redisTemplate;

    public void handleNotification(Long userId, String message) {

        String cooldownKey = "user:" + userId + ":notif_cooldown";
        String listKey = "user:" + userId + ":pending_notifs";

        if (Boolean.TRUE.equals(redisTemplate.hasKey(cooldownKey))) {
            redisTemplate.opsForList().rightPush(listKey, message);
        } else {
            System.out.println("Push Notification Sent to User");

            redisTemplate.opsForValue()
                    .set(cooldownKey, "1", 15, TimeUnit.MINUTES);
        }
    }

    @Scheduled(fixedRate = 300000)
    public void sweepNotifications() {

        Set<String> keys = redisTemplate.keys("user:*:pending_notifs");

        for (String key : keys) {
            List<Object> messages = redisTemplate.opsForList().range(key, 0, -1);

            if (messages != null && !messages.isEmpty()) {
                int count = messages.size();

                System.out.println("Summarized: Bot X and " + count + " others interacted.");

                redisTemplate.delete(key);
            }
        }
    }
}