package com.portfolio.admin_service.service;

import com.portfolio.admin_service.client.LeadsServiceClient;
import com.portfolio.admin_service.client.PortfolioServiceClient;
import com.portfolio.admin_service.dto.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("DashboardService Unit Tests")
class DashboardServiceTest {

    @Mock
    private PortfolioServiceClient portfolioClient;

    @Mock
    private LeadsServiceClient leadsClient;

    @InjectMocks
    private DashboardService dashboardService;

    private List<ProjectDto> testProjects;
    private List<CategoryDto> testCategories;
    private List<CertificateDto> testCertificates;
    private Page<LeadDto> testLeadsPage;

    @BeforeEach
    void setUp() {
        // Setup test projects
        ProjectDto project1 = new ProjectDto();
        project1.setId(1L);
        project1.setTitle("Project 1");
        project1.setCategory("Web Development");
        
        ProjectDto project2 = new ProjectDto();
        project2.setId(2L);
        project2.setTitle("Project 2");
        project2.setCategory("Web Development");
        
        ProjectDto project3 = new ProjectDto();
        project3.setId(3L);
        project3.setTitle("Project 3");
        project3.setCategory("Mobile Development");
        
        ProjectDto project4 = new ProjectDto();
        project4.setId(4L);
        project4.setTitle("Project 4");
        project4.setCategory(null); // Project without category
        
        testProjects = Arrays.asList(project1, project2, project3, project4);

        // Setup test categories
        CategoryDto category1 = new CategoryDto();
        category1.setId(1L);
        category1.setName("Web Development");
        
        CategoryDto category2 = new CategoryDto();
        category2.setId(2L);
        category2.setName("Mobile Development");
        
        testCategories = Arrays.asList(category1, category2);

        // Setup test certificates
        CertificateDto cert1 = new CertificateDto();
        cert1.setId(1L);
        cert1.setName("AWS Certified");
        
        CertificateDto cert2 = new CertificateDto();
        cert2.setId(2L);
        cert2.setName("Java Certification");
        
        testCertificates = Arrays.asList(cert1, cert2);

        // Setup test leads
        LeadDto lead1 = new LeadDto();
        lead1.setId(1L);
        lead1.setName("John Doe");
        lead1.setEmail("john@example.com");
        lead1.setStatus("NEW");
        lead1.setCreatedAt(LocalDateTime.now().minusDays(1));
        
        LeadDto lead2 = new LeadDto();
        lead2.setId(2L);
        lead2.setName("Jane Smith");
        lead2.setEmail("jane@example.com");
        lead2.setStatus("CONTACTED");
        lead2.setCreatedAt(LocalDateTime.now().minusDays(2));
        
        List<LeadDto> leadsList = Arrays.asList(lead1, lead2);
        testLeadsPage = new PageImpl<>(leadsList, PageRequest.of(0, 10), 2);
    }

    @Test
    @DisplayName("GetStats should return complete dashboard statistics")
    void testGetStatsSuccess() {
        // Given
        when(portfolioClient.getAllProjects()).thenReturn(testProjects);
        when(portfolioClient.getAllCategories()).thenReturn(testCategories);
        when(portfolioClient.getAllCertificates()).thenReturn(testCertificates);
        when(leadsClient.getLeads(null, 0, 1000)).thenReturn(testLeadsPage);
        when(leadsClient.getLeads("NEW", 0, 10)).thenReturn(
            new PageImpl<>(Collections.singletonList(testLeadsPage.getContent().get(0))));
        when(leadsClient.getLeads("CONTACTED", 0, 10)).thenReturn(
            new PageImpl<>(Collections.singletonList(testLeadsPage.getContent().get(1))));
        when(leadsClient.getLeads("QUALIFIED", 0, 10)).thenReturn(
            new PageImpl<>(Collections.emptyList()));
        when(leadsClient.getLeads(null, 0, 5)).thenReturn(
            new PageImpl<>(testLeadsPage.getContent().subList(0, Math.min(2, 5))));

        // When
        DashboardStatsDto result = dashboardService.getStats();

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getPortfolio()).isNotNull();
        assertThat(result.getLeads()).isNotNull();
        assertThat(result.getSystem()).isNotNull();

        // Verify portfolio stats
        PortfolioStatsDto portfolioStats = result.getPortfolio();
        assertThat(portfolioStats.getTotalProjects()).isEqualTo(4L);
        assertThat(portfolioStats.getTotalCategories()).isEqualTo(2L);
        assertThat(portfolioStats.getTotalCertificates()).isEqualTo(2L);
        
        // Verify projects by category (should exclude null category)
        Map<String, Long> projectsByCategory = portfolioStats.getProjectsByCategory();
        assertThat(projectsByCategory).isNotNull();
        assertThat(projectsByCategory.get("Web Development")).isEqualTo(2L);
        assertThat(projectsByCategory.get("Mobile Development")).isEqualTo(1L);
        assertThat(projectsByCategory).doesNotContainKey(null);

        // Verify leads stats
        LeadsStatsDto leadsStats = result.getLeads();
        assertThat(leadsStats.getTotal()).isEqualTo(2L);
        assertThat(leadsStats.getNewLeads()).isEqualTo(1L);
        assertThat(leadsStats.getContacted()).isEqualTo(1L);
        assertThat(leadsStats.getQualified()).isEqualTo(0L);
        assertThat(leadsStats.getRecentLeads()).isNotNull();
        assertThat(leadsStats.getRecentLeads().size()).isLessThanOrEqualTo(5);

        // Verify system stats
        SystemStatsDto systemStats = result.getSystem();
        assertThat(systemStats.getUptime()).isEqualTo("N/A");
        assertThat(systemStats.getLastUpdated()).isNotNull();

        // Verify all client methods were called
        verify(portfolioClient).getAllProjects();
        verify(portfolioClient).getAllCategories();
        verify(portfolioClient).getAllCertificates();
        verify(leadsClient).getLeads(null, 0, 1000);
        verify(leadsClient).getLeads("NEW", 0, 10);
        verify(leadsClient).getLeads("CONTACTED", 0, 10);
        verify(leadsClient).getLeads("QUALIFIED", 0, 10);
        verify(leadsClient).getLeads(null, 0, 5);
    }

    @Test
    @DisplayName("GetStats should handle empty portfolio data")
    void testGetStatsWithEmptyPortfolio() {
        // Given
        when(portfolioClient.getAllProjects()).thenReturn(Collections.emptyList());
        when(portfolioClient.getAllCategories()).thenReturn(Collections.emptyList());
        when(portfolioClient.getAllCertificates()).thenReturn(Collections.emptyList());
        when(leadsClient.getLeads(any(), anyInt(), anyInt())).thenReturn(
            new PageImpl<>(Collections.emptyList()));

        // When
        DashboardStatsDto result = dashboardService.getStats();

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getPortfolio().getTotalProjects()).isEqualTo(0L);
        assertThat(result.getPortfolio().getTotalCategories()).isEqualTo(0L);
        assertThat(result.getPortfolio().getTotalCertificates()).isEqualTo(0L);
        assertThat(result.getPortfolio().getProjectsByCategory()).isEmpty();
        assertThat(result.getLeads().getTotal()).isEqualTo(0L);
    }

    @Test
    @DisplayName("GetStats should handle projects without categories")
    void testGetStatsWithProjectsWithoutCategories() {
        // Given
        ProjectDto projectNoCategory = new ProjectDto();
        projectNoCategory.setId(1L);
        projectNoCategory.setTitle("Project Without Category");
        projectNoCategory.setCategory(null);
        
        when(portfolioClient.getAllProjects()).thenReturn(Collections.singletonList(projectNoCategory));
        when(portfolioClient.getAllCategories()).thenReturn(Collections.emptyList());
        when(portfolioClient.getAllCertificates()).thenReturn(Collections.emptyList());
        when(leadsClient.getLeads(any(), anyInt(), anyInt())).thenReturn(
            new PageImpl<>(Collections.emptyList()));

        // When
        DashboardStatsDto result = dashboardService.getStats();

        // Then
        assertThat(result.getPortfolio().getTotalProjects()).isEqualTo(1L);
        assertThat(result.getPortfolio().getProjectsByCategory()).isEmpty();
    }

    @Test
    @DisplayName("GetStats should correctly group projects by category")
    void testGetStatsProjectsByCategoryGrouping() {
        // Given
        ProjectDto web1 = new ProjectDto();
        web1.setCategory("Web Development");
        ProjectDto web2 = new ProjectDto();
        web2.setCategory("Web Development");
        ProjectDto mobile1 = new ProjectDto();
        mobile1.setCategory("Mobile Development");
        ProjectDto mobile2 = new ProjectDto();
        mobile2.setCategory("Mobile Development");
        ProjectDto mobile3 = new ProjectDto();
        mobile3.setCategory("Mobile Development");
        
        List<ProjectDto> projects = Arrays.asList(web1, web2, mobile1, mobile2, mobile3);
        
        when(portfolioClient.getAllProjects()).thenReturn(projects);
        when(portfolioClient.getAllCategories()).thenReturn(Collections.emptyList());
        when(portfolioClient.getAllCertificates()).thenReturn(Collections.emptyList());
        when(leadsClient.getLeads(any(), anyInt(), anyInt())).thenReturn(
            new PageImpl<>(Collections.emptyList()));

        // When
        DashboardStatsDto result = dashboardService.getStats();

        // Then
        Map<String, Long> projectsByCategory = result.getPortfolio().getProjectsByCategory();
        assertThat(projectsByCategory.get("Web Development")).isEqualTo(2L);
        assertThat(projectsByCategory.get("Mobile Development")).isEqualTo(3L);
    }

    @Test
    @DisplayName("GetStats should handle empty leads data")
    void testGetStatsWithEmptyLeads() {
        // Given
        when(portfolioClient.getAllProjects()).thenReturn(testProjects);
        when(portfolioClient.getAllCategories()).thenReturn(testCategories);
        when(portfolioClient.getAllCertificates()).thenReturn(testCertificates);
        when(leadsClient.getLeads(any(), anyInt(), anyInt())).thenReturn(
            new PageImpl<>(Collections.emptyList()));

        // When
        DashboardStatsDto result = dashboardService.getStats();

        // Then
        assertThat(result.getLeads().getTotal()).isEqualTo(0L);
        assertThat(result.getLeads().getNewLeads()).isEqualTo(0L);
        assertThat(result.getLeads().getContacted()).isEqualTo(0L);
        assertThat(result.getLeads().getQualified()).isEqualTo(0L);
        assertThat(result.getLeads().getRecentLeads()).isEmpty();
    }

    @Test
    @DisplayName("GetStats should limit recent leads to 5")
    void testGetStatsRecentLeadsLimit() {
        // Given
        List<LeadDto> manyLeads = Arrays.asList(
            createLead(1L, "Lead 1"),
            createLead(2L, "Lead 2"),
            createLead(3L, "Lead 3"),
            createLead(4L, "Lead 4"),
            createLead(5L, "Lead 5"),
            createLead(6L, "Lead 6"),
            createLead(7L, "Lead 7")
        );
        Page<LeadDto> leadsPage = new PageImpl<>(manyLeads, PageRequest.of(0, 10), 7);
        
        when(portfolioClient.getAllProjects()).thenReturn(Collections.emptyList());
        when(portfolioClient.getAllCategories()).thenReturn(Collections.emptyList());
        when(portfolioClient.getAllCertificates()).thenReturn(Collections.emptyList());
        when(leadsClient.getLeads(null, 0, 1000)).thenReturn(leadsPage);
        when(leadsClient.getLeads("NEW", 0, 10)).thenReturn(leadsPage);
        when(leadsClient.getLeads("CONTACTED", 0, 10)).thenReturn(
            new PageImpl<>(Collections.emptyList()));
        when(leadsClient.getLeads("QUALIFIED", 0, 10)).thenReturn(
            new PageImpl<>(Collections.emptyList()));
        when(leadsClient.getLeads(null, 0, 5)).thenReturn(
            new PageImpl<>(manyLeads.subList(0, 5)));

        // When
        DashboardStatsDto result = dashboardService.getStats();

        // Then
        assertThat(result.getLeads().getRecentLeads().size()).isLessThanOrEqualTo(5);
    }

    @Test
    @DisplayName("GetStats should include system stats with current timestamp")
    void testGetStatsSystemStats() {
        // Given
        LocalDateTime beforeCall = LocalDateTime.now();
        
        when(portfolioClient.getAllProjects()).thenReturn(Collections.emptyList());
        when(portfolioClient.getAllCategories()).thenReturn(Collections.emptyList());
        when(portfolioClient.getAllCertificates()).thenReturn(Collections.emptyList());
        when(leadsClient.getLeads(any(), anyInt(), anyInt())).thenReturn(
            new PageImpl<>(Collections.emptyList()));

        // When
        DashboardStatsDto result = dashboardService.getStats();
        LocalDateTime afterCall = LocalDateTime.now();

        // Then
        SystemStatsDto systemStats = result.getSystem();
        assertThat(systemStats.getUptime()).isEqualTo("N/A");
        assertThat(systemStats.getLastUpdated()).isNotNull();
        assertThat(systemStats.getLastUpdated())
            .isAfterOrEqualTo(beforeCall)
            .isBeforeOrEqualTo(afterCall);
    }

    // Helper method to create test leads
    private LeadDto createLead(Long id, String name) {
        LeadDto lead = new LeadDto();
        lead.setId(id);
        lead.setName(name);
        lead.setEmail(name.toLowerCase().replace(" ", "") + "@example.com");
        lead.setStatus("NEW");
        lead.setCreatedAt(LocalDateTime.now().minusDays(id));
        return lead;
    }
}

