package com.portfolio.auth_service.service;

import com.portfolio.auth_service.dto.LoginRequest;
import com.portfolio.auth_service.dto.LoginResponse;
import com.portfolio.auth_service.dto.RefreshTokenRequest;
import com.portfolio.auth_service.dto.UserResponse;
import com.portfolio.auth_service.entity.Admin;
import com.portfolio.auth_service.repository.AdminRepository;
import com.portfolio.auth_service.security.JwtTokenProvider;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("AuthService Unit Tests")
class AuthServiceTest {

    @Mock
    private AdminRepository adminRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtTokenProvider jwtTokenProvider;

    @Mock
    private TokenBlacklistService tokenBlacklistService;

    @InjectMocks
    private AuthService authService;

    private Admin testAdmin;
    private String hashedPassword;

    @BeforeEach
    void setUp() {
        testAdmin = new Admin();
        testAdmin.setId(1L);
        testAdmin.setUsername("admin");
        testAdmin.setEmail("admin@example.com");
        hashedPassword = "$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy";
        testAdmin.setPassword(hashedPassword);
    }

    @Test
    @DisplayName("Login should return tokens when credentials are valid")
    void testLoginSuccess() {
        // Given
        LoginRequest request = new LoginRequest();
        request.setUsername("admin");
        request.setPassword("admin123");
        when(adminRepository.findByUsername("admin")).thenReturn(Optional.of(testAdmin));
        when(passwordEncoder.matches("admin123", hashedPassword)).thenReturn(true);
        when(jwtTokenProvider.generateAccessToken("admin", 1L)).thenReturn("access-token");
        when(jwtTokenProvider.generateRefreshToken("admin")).thenReturn("refresh-token");
        when(jwtTokenProvider.getAccessTokenExpiration()).thenReturn(900000L);
        when(jwtTokenProvider.getRefreshTokenExpiration()).thenReturn(604800000L);

        // When
        LoginResponse response = authService.login(request);

        // Then
        assertThat(response).isNotNull();
        assertThat(response.getAccessToken()).isEqualTo("access-token");
        assertThat(response.getRefreshToken()).isEqualTo("refresh-token");
        assertThat(response.getTokenType()).isEqualTo("Bearer");
        assertThat(response.getExpiresIn()).isEqualTo(900L); // 900000 / 1000
        assertThat(response.getRefreshTokenExpiresIn()).isEqualTo(604800L); // 604800000 / 1000

        verify(adminRepository).findByUsername("admin");
        verify(passwordEncoder).matches("admin123", hashedPassword);
        verify(jwtTokenProvider).generateAccessToken("admin", 1L);
        verify(jwtTokenProvider).generateRefreshToken("admin");
    }

    @Test
    @DisplayName("Login should throw exception when username is invalid")
    void testLoginInvalidUsername() {
        // Given
        LoginRequest request = new LoginRequest();
        request.setUsername("invalid");
        request.setPassword("admin123");
        when(adminRepository.findByUsername("invalid")).thenReturn(Optional.empty());

        // When/Then
        assertThatThrownBy(() -> authService.login(request))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Invalid username or password");

        verify(adminRepository).findByUsername("invalid");
        verify(passwordEncoder, never()).matches(anyString(), anyString());
        verify(jwtTokenProvider, never()).generateAccessToken(anyString(), anyLong());
    }

    @Test
    @DisplayName("Login should throw exception when password is invalid")
    void testLoginInvalidPassword() {
        // Given
        LoginRequest request = new LoginRequest();
        request.setUsername("admin");
        request.setPassword("wrongpassword");
        when(adminRepository.findByUsername("admin")).thenReturn(Optional.of(testAdmin));
        when(passwordEncoder.matches("wrongpassword", hashedPassword)).thenReturn(false);

        // When/Then
        assertThatThrownBy(() -> authService.login(request))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Invalid username or password");

        verify(adminRepository).findByUsername("admin");
        verify(passwordEncoder).matches("wrongpassword", hashedPassword);
        verify(jwtTokenProvider, never()).generateAccessToken(anyString(), anyLong());
    }

    @Test
    @DisplayName("RefreshToken should return new tokens when refresh token is valid")
    void testRefreshTokenSuccess() {
        // Given
        RefreshTokenRequest request = new RefreshTokenRequest();
        request.setRefreshToken("valid-refresh-token");
        when(jwtTokenProvider.validateToken("valid-refresh-token")).thenReturn(true);
        when(tokenBlacklistService.isTokenBlacklisted("valid-refresh-token")).thenReturn(false);
        when(jwtTokenProvider.extractUsername("valid-refresh-token")).thenReturn("admin");
        when(adminRepository.findByUsername("admin")).thenReturn(Optional.of(testAdmin));
        when(jwtTokenProvider.generateAccessToken("admin", 1L)).thenReturn("new-access-token");
        when(jwtTokenProvider.generateRefreshToken("admin")).thenReturn("new-refresh-token");
        when(jwtTokenProvider.getAccessTokenExpiration()).thenReturn(900000L);
        when(jwtTokenProvider.getRefreshTokenExpiration()).thenReturn(604800000L);

        // When
        LoginResponse response = authService.refreshToken(request);

        // Then
        assertThat(response).isNotNull();
        assertThat(response.getAccessToken()).isEqualTo("new-access-token");
        assertThat(response.getRefreshToken()).isEqualTo("new-refresh-token");
        assertThat(response.getTokenType()).isEqualTo("Bearer");

        verify(jwtTokenProvider).validateToken("valid-refresh-token");
        verify(tokenBlacklistService).isTokenBlacklisted("valid-refresh-token");
        verify(jwtTokenProvider).extractUsername("valid-refresh-token");
        verify(adminRepository).findByUsername("admin");
    }

    @Test
    @DisplayName("RefreshToken should throw exception when refresh token is invalid")
    void testRefreshTokenInvalid() {
        // Given
        RefreshTokenRequest request = new RefreshTokenRequest();
        request.setRefreshToken("invalid-token");
        when(jwtTokenProvider.validateToken("invalid-token")).thenReturn(false);

        // When/Then
        assertThatThrownBy(() -> authService.refreshToken(request))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Invalid refresh token");

        verify(jwtTokenProvider).validateToken("invalid-token");
        verify(tokenBlacklistService, never()).isTokenBlacklisted(anyString());
    }

    @Test
    @DisplayName("RefreshToken should throw exception when refresh token is blacklisted")
    void testRefreshTokenBlacklisted() {
        // Given
        RefreshTokenRequest request = new RefreshTokenRequest();
        request.setRefreshToken("blacklisted-token");
        when(jwtTokenProvider.validateToken("blacklisted-token")).thenReturn(true);
        when(tokenBlacklistService.isTokenBlacklisted("blacklisted-token")).thenReturn(true);

        // When/Then
        assertThatThrownBy(() -> authService.refreshToken(request))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Refresh token has been revoked");

        verify(jwtTokenProvider).validateToken("blacklisted-token");
        verify(tokenBlacklistService).isTokenBlacklisted("blacklisted-token");
        verify(jwtTokenProvider, never()).extractUsername(anyString());
    }

    @Test
    @DisplayName("Logout should blacklist the token")
    void testLogoutSuccess() {
        // Given
        String token = "access-token";
        java.util.Date expiration = new java.util.Date(System.currentTimeMillis() + 900000);
        when(jwtTokenProvider.extractExpiration(token)).thenReturn(expiration);

        // When
        authService.logout(token);

        // Then
        verify(jwtTokenProvider).extractExpiration(token);
        verify(tokenBlacklistService).blacklistToken(token, expiration.getTime());
    }

    @Test
    @DisplayName("GetCurrentUser should return user info when user exists")
    void testGetCurrentUserSuccess() {
        // Given
        when(adminRepository.findByUsername("admin")).thenReturn(Optional.of(testAdmin));

        // When
        UserResponse response = authService.getCurrentUser("admin");

        // Then
        assertThat(response).isNotNull();
        assertThat(response.getId()).isEqualTo(1L);
        assertThat(response.getUsername()).isEqualTo("admin");
        assertThat(response.getEmail()).isEqualTo("admin@example.com");

        verify(adminRepository).findByUsername("admin");
    }

    @Test
    @DisplayName("GetCurrentUser should throw exception when user not found")
    void testGetCurrentUserNotFound() {
        // Given
        when(adminRepository.findByUsername("nonexistent")).thenReturn(Optional.empty());

        // When/Then
        assertThatThrownBy(() -> authService.getCurrentUser("nonexistent"))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("User not found");

        verify(adminRepository).findByUsername("nonexistent");
    }

    @Test
    @DisplayName("ResetAdminPassword should create admin if not exists")
    void testResetAdminPasswordCreateNew() {
        // Given
        when(adminRepository.findByUsername("admin")).thenReturn(Optional.empty());
        when(adminRepository.save(any(Admin.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(passwordEncoder.encode("admin123")).thenReturn("$2a$10$encoded");

        // When
        authService.resetAdminPassword();

        // Then
        verify(adminRepository).findByUsername("admin");
        verify(adminRepository).save(any(Admin.class));
        verify(passwordEncoder).encode("admin123");
    }

    @Test
    @DisplayName("ResetAdminPassword should update existing admin password")
    void testResetAdminPasswordUpdateExisting() {
        // Given
        when(adminRepository.findByUsername("admin")).thenReturn(Optional.of(testAdmin));
        when(adminRepository.save(any(Admin.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(passwordEncoder.encode("admin123")).thenReturn("$2a$10$newencoded");

        // When
        authService.resetAdminPassword();

        // Then
        verify(adminRepository).findByUsername("admin");
        verify(adminRepository).save(testAdmin);
        verify(passwordEncoder).encode("admin123");
        assertThat(testAdmin.getPassword()).isEqualTo("$2a$10$newencoded");
    }
}

