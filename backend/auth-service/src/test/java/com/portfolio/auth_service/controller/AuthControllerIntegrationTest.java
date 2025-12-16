package com.portfolio.auth_service.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.portfolio.auth_service.dto.LoginRequest;
import com.portfolio.auth_service.dto.LoginResponse;
import com.portfolio.auth_service.dto.RefreshTokenRequest;
import com.portfolio.auth_service.entity.Admin;
import com.portfolio.auth_service.repository.AdminRepository;
import com.portfolio.auth_service.security.JwtTokenProvider;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
@DisplayName("AuthController Integration Tests")
class AuthControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    private Admin testAdmin;
    private String accessToken;
    private String refreshToken;

    @BeforeEach
    void setUp() {
        // Clean database
        adminRepository.deleteAll();

        // Create test admin
        testAdmin = new Admin();
        testAdmin.setUsername("admin");
        testAdmin.setEmail("admin@example.com");
        testAdmin.setPassword(passwordEncoder.encode("admin123"));
        testAdmin = adminRepository.save(testAdmin);

        // Generate tokens for authenticated requests
        accessToken = jwtTokenProvider.generateAccessToken(testAdmin.getUsername(), testAdmin.getId());
        refreshToken = jwtTokenProvider.generateRefreshToken(testAdmin.getUsername());
    }

    @Test
    @DisplayName("POST /api/auth/login should return tokens when credentials are valid")
    void testLoginSuccess() throws Exception {
        // Given
        LoginRequest request = new LoginRequest();
        request.setUsername("admin");
        request.setPassword("admin123");

        // When/Then
        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accessToken").exists())
                .andExpect(jsonPath("$.refreshToken").exists())
                .andExpect(jsonPath("$.tokenType").value("Bearer"))
                .andExpect(jsonPath("$.expiresIn").value(900))
                .andExpect(jsonPath("$.refreshTokenExpiresIn").value(604800));
    }

    @Test
    @DisplayName("POST /api/auth/login should return 401 when username is invalid")
    void testLoginInvalidUsername() throws Exception {
        // Given
        LoginRequest request = new LoginRequest();
        request.setUsername("invalid");
        request.setPassword("admin123");

        // When/Then
        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.error").value("Unauthorized"))
                .andExpect(jsonPath("$.message").value("Invalid username or password"));
    }

    @Test
    @DisplayName("POST /api/auth/login should return 401 when password is invalid")
    void testLoginInvalidPassword() throws Exception {
        // Given
        LoginRequest request = new LoginRequest();
        request.setUsername("admin");
        request.setPassword("wrongpassword");

        // When/Then
        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.error").value("Unauthorized"))
                .andExpect(jsonPath("$.message").value("Invalid username or password"));
    }

    @Test
    @DisplayName("POST /api/auth/login should return 400 when request body is invalid")
    void testLoginInvalidRequest() throws Exception {
        // When/Then
        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"username\":\"\",\"password\":\"\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("POST /api/auth/refresh should return new tokens when refresh token is valid")
    void testRefreshTokenSuccess() throws Exception {
        // Given
        RefreshTokenRequest request = new RefreshTokenRequest();
        request.setRefreshToken(refreshToken);

        // When/Then
        mockMvc.perform(post("/api/auth/refresh")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accessToken").exists())
                .andExpect(jsonPath("$.refreshToken").exists())
                .andExpect(jsonPath("$.tokenType").value("Bearer"));
    }

    @Test
    @DisplayName("POST /api/auth/refresh should return 401 when refresh token is invalid")
    void testRefreshTokenInvalid() throws Exception {
        // Given
        RefreshTokenRequest request = new RefreshTokenRequest();
        request.setRefreshToken("invalid-token");

        // When/Then
        mockMvc.perform(post("/api/auth/refresh")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.error").exists());
    }

    @Test
    @DisplayName("POST /api/auth/logout should return 200 when token is valid")
    void testLogoutSuccess() throws Exception {
        // When/Then
        mockMvc.perform(post("/api/auth/logout")
                .header("Authorization", "Bearer " + accessToken))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("POST /api/auth/logout should return 401 when token is missing")
    void testLogoutWithoutToken() throws Exception {
        // When/Then
        mockMvc.perform(post("/api/auth/logout"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @DisplayName("GET /api/auth/me should return user info when authenticated")
    void testGetCurrentUserSuccess() throws Exception {
        // When/Then
        mockMvc.perform(get("/api/auth/me")
                .header("Authorization", "Bearer " + accessToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(testAdmin.getId()))
                .andExpect(jsonPath("$.username").value("admin"))
                .andExpect(jsonPath("$.email").value("admin@example.com"));
    }

    @Test
    @DisplayName("GET /api/auth/me should return 401 when not authenticated")
    void testGetCurrentUserUnauthorized() throws Exception {
        // When/Then
        mockMvc.perform(get("/api/auth/me"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @DisplayName("GET /api/auth/reset-password should reset admin password")
    void testResetPassword() throws Exception {
        // When/Then
        mockMvc.perform(get("/api/auth/reset-password"))
                .andExpect(status().isOk())
                .andExpect(content().string("Password reset to 'admin123'"));

        // Verify password was reset
        Admin updatedAdmin = adminRepository.findByUsername("admin").orElseThrow();
        assert passwordEncoder.matches("admin123", updatedAdmin.getPassword());
    }
}

