package com.portfolio.portfolio_service.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.portfolio.portfolio_service.dto.CategoryRequest;
import com.portfolio.portfolio_service.entity.Category;
import com.portfolio.portfolio_service.repository.CategoryRepository;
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
@DisplayName("CategoryController Integration Tests")
class CategoryControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private CategoryRepository categoryRepository;

    @Value("${jwt.secret:test-secret-key-for-testing-only-min-32-characters-long}")
    private String jwtSecret;

    private Category testCategory;
    private String accessToken;

    @BeforeEach
    void setUp() {
        // Clean database
        categoryRepository.deleteAll();

        // Create test category
        testCategory = new Category();
        testCategory.setName("Web Development");
        testCategory.setSlug("web-development");
        testCategory.setDescription("Web development projects");
        testCategory = categoryRepository.save(testCategory);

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
    @DisplayName("GET /api/categories returns all categories")
    void testGetAllCategories() throws Exception {
        // When/Then
        mockMvc.perform(get("/api/categories"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].name").value("Web Development"));
    }

    @Test
    @DisplayName("GET /api/categories/{id} returns category when found")
    void testGetCategoryByIdSuccess() throws Exception {
        // When/Then
        mockMvc.perform(get("/api/categories/" + testCategory.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(testCategory.getId()))
                .andExpect(jsonPath("$.name").value("Web Development"));
    }

    @Test
    @DisplayName("GET /api/categories/{id} returns 500 when not found")
    void testGetCategoryByIdNotFound() throws Exception {
        // When/Then
        mockMvc.perform(get("/api/categories/999"))
                .andExpect(status().isInternalServerError());
    }

    @Test
    @DisplayName("POST /api/categories creates category when authenticated")
    void testCreateCategorySuccess() throws Exception {
        // Given
        CategoryRequest request = new CategoryRequest();
        request.setName("Mobile Development");
        request.setSlug("mobile-development");
        request.setDescription("Mobile development projects");

        // When/Then
        mockMvc.perform(post("/api/categories")
                .header("Authorization", "Bearer " + accessToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Mobile Development"));
    }

    @Test
    @DisplayName("POST /api/categories returns 401 when not authenticated")
    void testCreateCategoryUnauthorized() throws Exception {
        // Given
        CategoryRequest request = new CategoryRequest();
        request.setName("Mobile Development");
        request.setSlug("mobile-development");

        // When/Then
        mockMvc.perform(post("/api/categories")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @DisplayName("POST /api/categories returns 400 when request is invalid")
    void testCreateCategoryInvalidRequest() throws Exception {
        // Given
        CategoryRequest request = new CategoryRequest();
        // Missing required fields

        // When/Then
        mockMvc.perform(post("/api/categories")
                .header("Authorization", "Bearer " + accessToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("PUT /api/categories/{id} updates category when authenticated")
    void testUpdateCategorySuccess() throws Exception {
        // Given
        CategoryRequest request = new CategoryRequest();
        request.setName("Updated Category");
        request.setSlug("web-development");
        request.setDescription("Updated description");

        // When/Then
        mockMvc.perform(put("/api/categories/" + testCategory.getId())
                .header("Authorization", "Bearer " + accessToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Category"));
    }

    @Test
    @DisplayName("PUT /api/categories/{id} returns 401 when not authenticated")
    void testUpdateCategoryUnauthorized() throws Exception {
        // Given
        CategoryRequest request = new CategoryRequest();
        request.setName("Updated Category");
        request.setSlug("web-development");

        // When/Then
        mockMvc.perform(put("/api/categories/" + testCategory.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @DisplayName("DELETE /api/categories/{id} deletes category when authenticated")
    void testDeleteCategorySuccess() throws Exception {
        // When/Then
        mockMvc.perform(delete("/api/categories/" + testCategory.getId())
                .header("Authorization", "Bearer " + accessToken))
                .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("DELETE /api/categories/{id} returns 401 when not authenticated")
    void testDeleteCategoryUnauthorized() throws Exception {
        // When/Then
        mockMvc.perform(delete("/api/categories/" + testCategory.getId()))
                .andExpect(status().isUnauthorized());
    }
}

