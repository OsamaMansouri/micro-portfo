package com.portfolio.portfolio_service.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.portfolio.portfolio_service.dto.CertificateRequest;
import com.portfolio.portfolio_service.entity.Certificate;
import com.portfolio.portfolio_service.repository.CertificateRepository;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
@DisplayName("CertificateController Integration Tests")
class CertificateControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private CertificateRepository certificateRepository;

    @Value("${jwt.secret:test-secret-key-for-testing-only-min-32-characters-long}")
    private String jwtSecret;

    private Certificate testCertificate;
    private String accessToken;

    @BeforeEach
    void setUp() {
        // Clean database
        certificateRepository.deleteAll();

        // Create test certificate
        testCertificate = new Certificate();
        testCertificate.setName("AWS Certified Solutions Architect");
        testCertificate.setIssuer("Amazon Web Services");
        testCertificate.setDate("2024-01-15");
        testCertificate.setCategory("Cloud");
        testCertificate.setBadge("https://example.com/badge.png");
        testCertificate = certificateRepository.save(testCertificate);

        // Generate valid JWT token for testing
        accessToken = generateTestToken();
    }

    private String generateTestToken() {
        SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
        Date expiration = new Date(System.currentTimeMillis() + 900000); // 15 minutes
        
        return Jwts.builder()
                .subject("admin")
                .claim("userId", 1L)
                .claim("username", "admin")
                .issuedAt(new Date())
                .expiration(expiration)
                .signWith(key)
                .compact();
    }

    @Test
    @DisplayName("GET /api/certificates returns all certificates")
    void testGetAllCertificates() throws Exception {
        // When/Then
        mockMvc.perform(get("/api/certificates"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].name").value("AWS Certified Solutions Architect"));
    }

    @Test
    @DisplayName("GET /api/certificates?category=Cloud returns filtered certificates")
    void testGetCertificatesByCategory() throws Exception {
        // When/Then
        mockMvc.perform(get("/api/certificates")
                .param("category", "Cloud"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].category").value("Cloud"));
    }

    @Test
    @DisplayName("GET /api/certificates/{id} returns certificate when found")
    void testGetCertificateByIdSuccess() throws Exception {
        // When/Then
        mockMvc.perform(get("/api/certificates/" + testCertificate.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(testCertificate.getId()))
                .andExpect(jsonPath("$.name").value("AWS Certified Solutions Architect"));
    }

    @Test
    @DisplayName("GET /api/certificates/{id} returns 500 when not found")
    void testGetCertificateByIdNotFound() throws Exception {
        // When/Then
        mockMvc.perform(get("/api/certificates/999"))
                .andExpect(status().isInternalServerError());
    }

    @Test
    @DisplayName("POST /api/certificates creates certificate when authenticated")
    void testCreateCertificateSuccess() throws Exception {
        // Given
        CertificateRequest request = new CertificateRequest();
        request.setName("Google Cloud Professional");
        request.setIssuer("Google");
        request.setDate("2024-06-01");
        request.setCategory("Cloud");
        request.setBadge("https://example.com/badge2.png");

        // When/Then
        mockMvc.perform(post("/api/certificates")
                .header("Authorization", "Bearer " + accessToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Google Cloud Professional"));
    }

    @Test
    @DisplayName("POST /api/certificates returns 401 when not authenticated")
    void testCreateCertificateUnauthorized() throws Exception {
        // Given
        CertificateRequest request = new CertificateRequest();
        request.setName("Google Cloud Professional");
        request.setIssuer("Google");

        // When/Then
        mockMvc.perform(post("/api/certificates")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @DisplayName("POST /api/certificates returns 400 when request is invalid")
    void testCreateCertificateInvalidRequest() throws Exception {
        // Given
        CertificateRequest request = new CertificateRequest();
        // Missing required fields

        // When/Then
        mockMvc.perform(post("/api/certificates")
                .header("Authorization", "Bearer " + accessToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("PUT /api/certificates/{id} updates certificate when authenticated")
    void testUpdateCertificateSuccess() throws Exception {
        // Given
        CertificateRequest request = new CertificateRequest();
        request.setName("Updated Certificate");
        request.setIssuer("Updated Issuer");
        request.setDate("2025-01-15");
        request.setCategory("Cloud");

        // When/Then
        mockMvc.perform(put("/api/certificates/" + testCertificate.getId())
                .header("Authorization", "Bearer " + accessToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Certificate"));
    }

    @Test
    @DisplayName("PUT /api/certificates/{id} returns 401 when not authenticated")
    void testUpdateCertificateUnauthorized() throws Exception {
        // Given
        CertificateRequest request = new CertificateRequest();
        request.setName("Updated Certificate");
        request.setIssuer("Updated Issuer");

        // When/Then
        mockMvc.perform(put("/api/certificates/" + testCertificate.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @DisplayName("DELETE /api/certificates/{id} deletes certificate when authenticated")
    void testDeleteCertificateSuccess() throws Exception {
        // When/Then
        mockMvc.perform(delete("/api/certificates/" + testCertificate.getId())
                .header("Authorization", "Bearer " + accessToken))
                .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("DELETE /api/certificates/{id} returns 401 when not authenticated")
    void testDeleteCertificateUnauthorized() throws Exception {
        // When/Then
        mockMvc.perform(delete("/api/certificates/" + testCertificate.getId()))
                .andExpect(status().isUnauthorized());
    }
}

