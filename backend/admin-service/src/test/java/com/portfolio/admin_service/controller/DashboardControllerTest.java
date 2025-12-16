package com.portfolio.admin_service.controller;

import com.portfolio.admin_service.dto.DashboardStatsDto;
import com.portfolio.admin_service.dto.LeadsStatsDto;
import com.portfolio.admin_service.dto.PortfolioStatsDto;
import com.portfolio.admin_service.dto.SystemStatsDto;
import com.portfolio.admin_service.security.JwtAuthenticationFilter;
import com.portfolio.admin_service.security.JwtTokenProvider;
import com.portfolio.admin_service.service.DashboardService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Map;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = {DashboardController.class},
    includeFilters = @ComponentScan.Filter(
        type = FilterType.ASSIGNABLE_TYPE,
        classes = {com.portfolio.admin_service.exception.GlobalExceptionHandler.class}
    ),
    excludeFilters = @ComponentScan.Filter(
        type = FilterType.ASSIGNABLE_TYPE,
        classes = {com.portfolio.admin_service.config.SecurityConfig.class}
    ),
    excludeAutoConfiguration = {
        org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration.class,
        org.springframework.boot.autoconfigure.security.servlet.SecurityFilterAutoConfiguration.class
    })
@DisplayName("DashboardController Unit Tests")
class DashboardControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private DashboardService dashboardService;

    @MockBean
    private JwtTokenProvider jwtTokenProvider;

    @MockBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Test
    @DisplayName("GetStats should return 200 OK with dashboard statistics")
    void testGetStatsSuccess() throws Exception {
        // Given
        PortfolioStatsDto portfolioStats = new PortfolioStatsDto(
            10L, 5L, 8L, Map.of("Web Development", 5L, "Mobile Development", 5L)
        );
        
        LeadsStatsDto leadsStats = new LeadsStatsDto(
            20L, 5L, 10L, 5L, Collections.emptyList()
        );
        
        SystemStatsDto systemStats = new SystemStatsDto(
            "N/A", LocalDateTime.now()
        );
        
        DashboardStatsDto dashboardStats = new DashboardStatsDto(
            portfolioStats, leadsStats, systemStats
        );
        
        when(dashboardService.getStats()).thenReturn(dashboardStats);

        // When/Then
        mockMvc.perform(get("/api/admin/dashboard/stats")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("GetStats should return 200 OK with empty statistics")
    void testGetStatsWithEmptyData() throws Exception {
        // Given
        PortfolioStatsDto portfolioStats = new PortfolioStatsDto(
            0L, 0L, 0L, Collections.emptyMap()
        );
        
        LeadsStatsDto leadsStats = new LeadsStatsDto(
            0L, 0L, 0L, 0L, Collections.emptyList()
        );
        
        SystemStatsDto systemStats = new SystemStatsDto(
            "N/A", LocalDateTime.now()
        );
        
        DashboardStatsDto dashboardStats = new DashboardStatsDto(
            portfolioStats, leadsStats, systemStats
        );
        
        when(dashboardService.getStats()).thenReturn(dashboardStats);

        // When/Then
        mockMvc.perform(get("/api/admin/dashboard/stats")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("GetStats should handle service exceptions gracefully")
    void testGetStatsServiceException() throws Exception {
        // Given
        when(dashboardService.getStats())
            .thenThrow(new RuntimeException("Service unavailable"));

        // When/Then
        mockMvc.perform(get("/api/admin/dashboard/stats")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isInternalServerError());
    }

    @Test
    @DisplayName("GetStats endpoint should be accessible at correct path")
    void testGetStatsEndpointPath() throws Exception {
        // Given
        DashboardStatsDto dashboardStats = new DashboardStatsDto(
            new PortfolioStatsDto(0L, 0L, 0L, Collections.emptyMap()),
            new LeadsStatsDto(0L, 0L, 0L, 0L, Collections.emptyList()),
            new SystemStatsDto("N/A", LocalDateTime.now())
        );
        
        when(dashboardService.getStats()).thenReturn(dashboardStats);

        // When/Then
        mockMvc.perform(get("/api/admin/dashboard/stats")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }
}

