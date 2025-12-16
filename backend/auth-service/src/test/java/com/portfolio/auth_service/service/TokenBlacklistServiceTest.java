package com.portfolio.auth_service.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;

import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("TokenBlacklistService Unit Tests")
class TokenBlacklistServiceTest {

    @Mock
    private RedisTemplate<String, String> redisTemplate;

    @Mock
    private ValueOperations<String, String> valueOperations;

    @InjectMocks
    private TokenBlacklistService tokenBlacklistService;

    @Test
    @DisplayName("BlacklistToken should add token to Redis when TTL is positive")
    void testBlacklistTokenSuccess() {
        // Given
        String token = "test-token";
        long expirationTime = System.currentTimeMillis() + 900000; // 15 minutes from now
        when(redisTemplate.opsForValue()).thenReturn(valueOperations);

        // When
        tokenBlacklistService.blacklistToken(token, expirationTime);

        // Then
        verify(redisTemplate).opsForValue();
        verify(valueOperations).set(
                eq("blacklist:test-token"),
                eq("true"),
                anyLong(), // TTL may vary slightly
                eq(TimeUnit.MILLISECONDS)
        );
    }

    @Test
    @DisplayName("BlacklistToken should not add token when TTL is negative")
    void testBlacklistTokenExpired() {
        // Given
        String token = "expired-token";
        long expirationTime = System.currentTimeMillis() - 1000; // Already expired

        // When
        tokenBlacklistService.blacklistToken(token, expirationTime);

        // Then - Should not call Redis at all when token is expired
        verify(redisTemplate, never()).opsForValue();
        verify(valueOperations, never()).set(anyString(), anyString(), anyLong(), any(TimeUnit.class));
    }

    @Test
    @DisplayName("BlacklistToken should handle Redis exception gracefully")
    void testBlacklistTokenRedisException() {
        // Given
        String token = "test-token";
        long expirationTime = System.currentTimeMillis() + 900000;
        when(redisTemplate.opsForValue()).thenThrow(new RuntimeException("Redis connection failed"));

        // When - Should not throw exception
        tokenBlacklistService.blacklistToken(token, expirationTime);

        // Then - Exception should be caught and logged, but not thrown
        verify(redisTemplate).opsForValue();
    }

    @Test
    @DisplayName("IsTokenBlacklisted should return true when token is blacklisted")
    void testIsTokenBlacklistedTrue() {
        // Given
        String token = "blacklisted-token";
        when(redisTemplate.hasKey("blacklist:blacklisted-token")).thenReturn(true);

        // When
        boolean isBlacklisted = tokenBlacklistService.isTokenBlacklisted(token);

        // Then
        assertThat(isBlacklisted).isTrue();
        verify(redisTemplate).hasKey("blacklist:blacklisted-token");
    }

    @Test
    @DisplayName("IsTokenBlacklisted should return false when token is not blacklisted")
    void testIsTokenBlacklistedFalse() {
        // Given
        String token = "valid-token";
        when(redisTemplate.hasKey("blacklist:valid-token")).thenReturn(false);

        // When
        boolean isBlacklisted = tokenBlacklistService.isTokenBlacklisted(token);

        // Then
        assertThat(isBlacklisted).isFalse();
        verify(redisTemplate).hasKey("blacklist:valid-token");
    }

    @Test
    @DisplayName("IsTokenBlacklisted should return false when Redis is unavailable")
    void testIsTokenBlacklistedRedisException() {
        // Given
        String token = "test-token";
        when(redisTemplate.hasKey(anyString())).thenThrow(new RuntimeException("Redis connection failed"));

        // When
        boolean isBlacklisted = tokenBlacklistService.isTokenBlacklisted(token);

        // Then - Should return false (token considered valid) when Redis is down
        assertThat(isBlacklisted).isFalse();
        verify(redisTemplate).hasKey("blacklist:test-token");
    }

    @Test
    @DisplayName("IsTokenBlacklisted should return false when Redis returns null")
    void testIsTokenBlacklistedNull() {
        // Given
        String token = "test-token";
        when(redisTemplate.hasKey("blacklist:test-token")).thenReturn(null);

        // When
        boolean isBlacklisted = tokenBlacklistService.isTokenBlacklisted(token);

        // Then
        assertThat(isBlacklisted).isFalse();
        verify(redisTemplate).hasKey("blacklist:test-token");
    }
}

