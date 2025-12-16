package com.portfolio.portfolio_service.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.portfolio.portfolio_service.dto.ProjectRequest;
import com.portfolio.portfolio_service.entity.Category;
import com.portfolio.portfolio_service.entity.Project;
import com.portfolio.portfolio_service.repository.CategoryRepository;
import com.portfolio.portfolio_service.repository.ProjectRepository;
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
@DisplayName("ProjectController Integration Tests")
class ProjectControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Value("${jwt.secret:test-secret-key-for-testing-only-min-32-characters-long}")
    private String jwtSecret;

    private Category testCategory;
    private Project testProject;
    private String accessToken;

    @BeforeEach
    void setUp() {
        // Clean database
        projectRepository.deleteAll();
        categoryRepository.deleteAll();

        // Create test category
        testCategory = new Category();
        testCategory.setName("Web Development");
        testCategory.setSlug("web-development");
        testCategory = categoryRepository.save(testCategory);

        // Create test project
        testProject = new Project();
        testProject.setTitle("Test Project");
        testProject.setCategory(testCategory);
        testProject.setYear("2024");
        testProject.setFeatured(false);
        testProject = projectRepository.save(testProject);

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
    @DisplayName("GET /api/projects returns all projects")
    void testGetAllProjects() throws Exception {
        // When/Then
        mockMvc.perform(get("/api/projects"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].title").value("Test Project"));
    }

    @Test
    @DisplayName("GET /api/projects?category=web-development returns filtered projects")
    void testGetProjectsByCategory() throws Exception {
        // When/Then
        mockMvc.perform(get("/api/projects")
                .param("category", "web-development"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].title").value("Test Project"));
    }

    @Test
    @DisplayName("GET /api/projects/{id} returns project when found")
    void testGetProjectByIdSuccess() throws Exception {
        // When/Then
        mockMvc.perform(get("/api/projects/" + testProject.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(testProject.getId()))
                .andExpect(jsonPath("$.title").value("Test Project"));
    }

    @Test
    @DisplayName("GET /api/projects/{id} returns 500 when not found")
    void testGetProjectByIdNotFound() throws Exception {
        // When/Then
        mockMvc.perform(get("/api/projects/999"))
                .andExpect(status().isInternalServerError());
    }

    @Test
    @DisplayName("POST /api/projects creates project when authenticated")
    void testCreateProjectSuccess() throws Exception {
        // Given
        ProjectRequest request = new ProjectRequest();
        request.setTitle("New Project");
        request.setCategoryId(testCategory.getId());
        request.setYear("2025");
        request.setFeatured(false);

        // When/Then
        mockMvc.perform(post("/api/projects")
                .header("Authorization", "Bearer " + accessToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("New Project"));
    }

    @Test
    @DisplayName("POST /api/projects returns 401 when not authenticated")
    void testCreateProjectUnauthorized() throws Exception {
        // Given
        ProjectRequest request = new ProjectRequest();
        request.setTitle("New Project");
        request.setCategoryId(testCategory.getId());

        // When/Then
        mockMvc.perform(post("/api/projects")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @DisplayName("POST /api/projects returns 400 when request is invalid")
    void testCreateProjectInvalidRequest() throws Exception {
        // Given
        ProjectRequest request = new ProjectRequest();
        // Missing required fields

        // When/Then
        mockMvc.perform(post("/api/projects")
                .header("Authorization", "Bearer " + accessToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("PUT /api/projects/{id} updates project when authenticated")
    void testUpdateProjectSuccess() throws Exception {
        // Given
        ProjectRequest request = new ProjectRequest();
        request.setTitle("Updated Project");
        request.setCategoryId(testCategory.getId());
        request.setYear("2025");

        // When/Then
        mockMvc.perform(put("/api/projects/" + testProject.getId())
                .header("Authorization", "Bearer " + accessToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Updated Project"));
    }

    @Test
    @DisplayName("PUT /api/projects/{id} returns 401 when not authenticated")
    void testUpdateProjectUnauthorized() throws Exception {
        // Given
        ProjectRequest request = new ProjectRequest();
        request.setTitle("Updated Project");
        request.setCategoryId(testCategory.getId());

        // When/Then
        mockMvc.perform(put("/api/projects/" + testProject.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @DisplayName("DELETE /api/projects/{id} deletes project when authenticated")
    void testDeleteProjectSuccess() throws Exception {
        // When/Then
        mockMvc.perform(delete("/api/projects/" + testProject.getId())
                .header("Authorization", "Bearer " + accessToken))
                .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("DELETE /api/projects/{id} returns 401 when not authenticated")
    void testDeleteProjectUnauthorized() throws Exception {
        // When/Then
        mockMvc.perform(delete("/api/projects/" + testProject.getId()))
                .andExpect(status().isUnauthorized());
    }
}

