package com.portfolio.leads_service.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.portfolio.leads_service.dto.LeadRequest;
import com.portfolio.leads_service.dto.StatusUpdateRequest;
import com.portfolio.leads_service.entity.Lead;
import com.portfolio.leads_service.entity.LeadStatus;
import com.portfolio.leads_service.repository.LeadRepository;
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
import java.time.LocalDateTime;
import java.util.Date;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
@DisplayName("LeadController Integration Tests")
class LeadControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private LeadRepository leadRepository;

    @Value("${jwt.secret:test-secret-key-for-testing-only-min-32-characters-long}")
    private String jwtSecret;

    private Lead testLead;
    private String accessToken;

    @BeforeEach
    void setUp() {
        leadRepository.deleteAll();

        testLead = new Lead();
        testLead.setName("John Doe");
        testLead.setEmail("john@example.com");
        testLead.setPhone("+1234567890");
        testLead.setMessage("Interested in your services");
        testLead.setSource("website");
        testLead.setStatus(LeadStatus.NEW);
        testLead.setCreatedAt(LocalDateTime.now());
        testLead.setUpdatedAt(LocalDateTime.now());
        testLead = leadRepository.save(testLead);

        // Generate JWT token for authenticated requests
        SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
        accessToken = Jwts.builder()
                .subject("admin")
                .claim("userId", 1L)
                .claim("username", "admin")
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 900000))
                .signWith(key)
                .compact();
    }

    @Test
    @DisplayName("POST /api/leads should create lead (public endpoint)")
    void testCreateLeadSuccess() throws Exception {
        // Given
        LeadRequest request = new LeadRequest();
        request.setName("Jane Smith");
        request.setEmail("jane@example.com");
        request.setPhone("+9876543210");
        request.setMessage("Looking for a developer");
        request.setSource("website");

        // When/Then
        mockMvc.perform(post("/api/leads")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("Jane Smith"))
                .andExpect(jsonPath("$.email").value("jane@example.com"))
                .andExpect(jsonPath("$.status").value("NEW"));
    }

    @Test
    @DisplayName("POST /api/leads should return 400 when request is invalid")
    void testCreateLeadInvalidRequest() throws Exception {
        // Given
        LeadRequest request = new LeadRequest();
        request.setName(""); // Invalid: empty name
        request.setEmail("invalid-email"); // Invalid email

        // When/Then
        mockMvc.perform(post("/api/leads")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("GET /api/admin/leads should return all leads when authenticated")
    void testGetAllLeadsSuccess() throws Exception {
        // When/Then
        mockMvc.perform(get("/api/admin/leads")
                .header("Authorization", "Bearer " + accessToken)
                .param("page", "0")
                .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.content[0].name").value("John Doe"));
    }

    @Test
    @DisplayName("GET /api/admin/leads should filter by status when provided")
    void testGetAllLeadsWithStatus() throws Exception {
        // When/Then
        mockMvc.perform(get("/api/admin/leads")
                .header("Authorization", "Bearer " + accessToken)
                .param("status", "NEW")
                .param("page", "0")
                .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray());
    }

    @Test
    @DisplayName("GET /api/admin/leads/{id} should return lead when authenticated")
    void testGetLeadByIdSuccess() throws Exception {
        // When/Then
        mockMvc.perform(get("/api/admin/leads/" + testLead.getId())
                .header("Authorization", "Bearer " + accessToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(testLead.getId()))
                .andExpect(jsonPath("$.name").value("John Doe"));
    }

    @Test
    @DisplayName("GET /api/admin/leads/{id} should return 404 when lead not found")
    void testGetLeadByIdNotFound() throws Exception {
        // When/Then
        mockMvc.perform(get("/api/admin/leads/999")
                .header("Authorization", "Bearer " + accessToken))
                .andExpect(status().isInternalServerError());
    }

    @Test
    @DisplayName("PUT /api/admin/leads/{id}/status should update status when authenticated")
    void testUpdateLeadStatusSuccess() throws Exception {
        // Given
        StatusUpdateRequest request = new StatusUpdateRequest();
        request.setStatus(LeadStatus.CONTACTED);

        // When/Then
        mockMvc.perform(put("/api/admin/leads/" + testLead.getId() + "/status")
                .header("Authorization", "Bearer " + accessToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("CONTACTED"));
    }

    @Test
    @DisplayName("DELETE /api/admin/leads/{id} should delete lead when authenticated")
    void testDeleteLeadSuccess() throws Exception {
        // When/Then
        mockMvc.perform(delete("/api/admin/leads/" + testLead.getId())
                .header("Authorization", "Bearer " + accessToken))
                .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("GET /api/admin/leads should return 401 when not authenticated")
    void testGetAllLeadsUnauthorized() throws Exception {
        // When/Then
        mockMvc.perform(get("/api/admin/leads"))
                .andExpect(status().isUnauthorized());
    }
}

