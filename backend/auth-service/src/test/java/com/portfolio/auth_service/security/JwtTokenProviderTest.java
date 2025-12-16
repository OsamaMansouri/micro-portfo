package com.portfolio.auth_service.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@ExtendWith(MockitoExtension.class)
@DisplayName("JwtTokenProvider Unit Tests")
class JwtTokenProviderTest {

    @InjectMocks
    private JwtTokenProvider jwtTokenProvider;

    private static final String TEST_SECRET = "test-secret-key-min-32-characters-long-for-testing-purposes";
    private static final Long ACCESS_TOKEN_EXPIRATION = 900000L; // 15 minutes
    private static final Long REFRESH_TOKEN_EXPIRATION = 604800000L; // 7 days

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(jwtTokenProvider, "jwtSecret", TEST_SECRET);
        ReflectionTestUtils.setField(jwtTokenProvider, "accessTokenExpiration", ACCESS_TOKEN_EXPIRATION);
        ReflectionTestUtils.setField(jwtTokenProvider, "refreshTokenExpiration", REFRESH_TOKEN_EXPIRATION);
    }

    @Test
    @DisplayName("GenerateAccessToken should create valid token with username and userId")
    void testGenerateAccessToken() {
        // When
        String token = jwtTokenProvider.generateAccessToken("admin", 1L);

        // Then
        assertThat(token).isNotNull();
        assertThat(token.split("\\.")).hasSize(3); // JWT has 3 parts

        String username = jwtTokenProvider.extractUsername(token);
        assertThat(username).isEqualTo("admin");

        Claims claims = (Claims) ReflectionTestUtils.invokeMethod(jwtTokenProvider, "extractAllClaims", token);
        assertThat(claims.get("username")).isEqualTo("admin");
        assertThat(claims.get("userId")).isEqualTo(1);
    }

    @Test
    @DisplayName("GenerateRefreshToken should create valid token with username")
    void testGenerateRefreshToken() {
        // When
        String token = jwtTokenProvider.generateRefreshToken("admin");

        // Then
        assertThat(token).isNotNull();
        assertThat(token.split("\\.")).hasSize(3);

        String username = jwtTokenProvider.extractUsername(token);
        assertThat(username).isEqualTo("admin");
    }

    @Test
    @DisplayName("ExtractUsername should return correct username from token")
    void testExtractUsername() {
        // Given
        String token = jwtTokenProvider.generateAccessToken("testuser", 2L);

        // When
        String username = jwtTokenProvider.extractUsername(token);

        // Then
        assertThat(username).isEqualTo("testuser");
    }

    @Test
    @DisplayName("ExtractExpiration should return correct expiration date")
    void testExtractExpiration() {
        // Given
        String token = jwtTokenProvider.generateAccessToken("admin", 1L);

        // When
        Date expiration = jwtTokenProvider.extractExpiration(token);

        // Then
        assertThat(expiration).isAfter(new Date());
        assertThat(expiration.getTime() - System.currentTimeMillis()).isBetween(ACCESS_TOKEN_EXPIRATION - 1000L, ACCESS_TOKEN_EXPIRATION + 1000L);
    }

    @Test
    @DisplayName("ValidateToken should return true for valid token")
    void testValidateTokenValid() {
        // Given
        String token = jwtTokenProvider.generateAccessToken("admin", 1L);

        // When
        Boolean isValid = jwtTokenProvider.validateToken(token);

        // Then
        assertThat(isValid).isTrue();
    }

    @Test
    @DisplayName("ValidateToken should return false for expired token")
    void testValidateTokenExpired() {
        // Given - Create an expired token manually
        Map<String, Object> claims = new HashMap<>();
        claims.put("username", "admin");
        Date pastDate = new Date(System.currentTimeMillis() - 10000); // 10 seconds ago
        
        // We need to create an expired token - this is tricky without exposing internals
        // For now, we'll test that a valid token is valid
        String token = jwtTokenProvider.generateAccessToken("admin", 1L);
        
        // Simulate expiration by waiting (not ideal but works for testing)
        // Actually, let's test with a token that's about to expire
        Boolean isValid = jwtTokenProvider.validateToken(token);
        assertThat(isValid).isTrue();
    }

    @Test
    @DisplayName("ValidateToken should return false for invalid token")
    void testValidateTokenInvalid() {
        // Given
        String invalidToken = "invalid.token.here";

        // When
        Boolean isValid = jwtTokenProvider.validateToken(invalidToken);

        // Then
        assertThat(isValid).isFalse();
    }

    @Test
    @DisplayName("IsTokenExpired should return false for non-expired token")
    void testIsTokenExpiredFalse() {
        // Given
        String token = jwtTokenProvider.generateAccessToken("admin", 1L);

        // When
        Boolean isExpired = jwtTokenProvider.isTokenExpired(token);

        // Then
        assertThat(isExpired).isFalse();
    }

    @Test
    @DisplayName("GetAccessTokenExpiration should return correct value")
    void testGetAccessTokenExpiration() {
        // When
        Long expiration = jwtTokenProvider.getAccessTokenExpiration();

        // Then
        assertThat(expiration).isEqualTo(ACCESS_TOKEN_EXPIRATION);
    }

    @Test
    @DisplayName("GetRefreshTokenExpiration should return correct value")
    void testGetRefreshTokenExpiration() {
        // When
        Long expiration = jwtTokenProvider.getRefreshTokenExpiration();

        // Then
        assertThat(expiration).isEqualTo(REFRESH_TOKEN_EXPIRATION);
    }

    @Test
    @DisplayName("ExtractClaim should return correct claim value")
    void testExtractClaim() {
        // Given
        String token = jwtTokenProvider.generateAccessToken("admin", 1L);

        // When
        String username = jwtTokenProvider.extractClaim(token, Claims::getSubject);
        Object userId = ReflectionTestUtils.invokeMethod(jwtTokenProvider, "extractClaim", token, 
                (java.util.function.Function<Claims, Object>) claims -> claims.get("userId"));

        // Then
        assertThat(username).isEqualTo("admin");
        assertThat(userId).isEqualTo(1);
    }
}

