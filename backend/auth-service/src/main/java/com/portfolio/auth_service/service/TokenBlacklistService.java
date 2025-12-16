package com.portfolio.auth_service.service;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class TokenBlacklistService {
    
    private final RedisTemplate<String, String> redisTemplate;
    private static final String BLACKLIST_PREFIX = "blacklist:";
    
    public TokenBlacklistService(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }
    
    public void blacklistToken(String token, long expirationTimeInMillis) {
        try {
            long ttl = expirationTimeInMillis - System.currentTimeMillis();
            if (ttl > 0) {
                redisTemplate.opsForValue().set(
                    BLACKLIST_PREFIX + token, 
                    "true", 
                    ttl, 
                    TimeUnit.MILLISECONDS
                );
            }
        } catch (Exception e) {
            // Si Redis n'est pas disponible, logger l'erreur mais ne pas faire échouer le logout
            System.err.println("Warning: Redis not available, token blacklist failed: " + e.getMessage());
        }
    }
    
    public boolean isTokenBlacklisted(String token) {
        try {
            return Boolean.TRUE.equals(redisTemplate.hasKey(BLACKLIST_PREFIX + token));
        } catch (Exception e) {
            // Si Redis n'est pas disponible, considérer le token comme valide
            System.err.println("Warning: Redis not available, token blacklist check skipped: " + e.getMessage());
            return false;
        }
    }
}