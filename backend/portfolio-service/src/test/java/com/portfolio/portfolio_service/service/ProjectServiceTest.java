package com.portfolio.portfolio_service.service;

import com.portfolio.portfolio_service.dto.ProjectDto;
import com.portfolio.portfolio_service.dto.ProjectRequest;
import com.portfolio.portfolio_service.entity.Category;
import com.portfolio.portfolio_service.entity.Project;
import com.portfolio.portfolio_service.mapper.PortfolioMapper;
import com.portfolio.portfolio_service.repository.CategoryRepository;
import com.portfolio.portfolio_service.repository.ProjectRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("ProjectService Unit Tests")
class ProjectServiceTest {

    @Mock
    private ProjectRepository projectRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @Mock
    private PortfolioMapper mapper;

    @InjectMocks
    private ProjectService projectService;

    private Category testCategory;
    private Project testProject;
    private ProjectDto testProjectDto;
    private ProjectRequest testProjectRequest;

    @BeforeEach
    void setUp() {
        testCategory = new Category();
        testCategory.setId(1L);
        testCategory.setName("Web Development");
        testCategory.setSlug("web-development");

        testProject = new Project();
        testProject.setId(1L);
        testProject.setTitle("Test Project");
        testProject.setCategory(testCategory);
        testProject.setYear("2024");
        testProject.setFeatured(false);

        testProjectDto = new ProjectDto();
        testProjectDto.setId(1L);
        testProjectDto.setTitle("Test Project");
        testProjectDto.setCategory("Web Development");
        testProjectDto.setYear("2024");

        testProjectRequest = new ProjectRequest();
        testProjectRequest.setTitle("Test Project");
        testProjectRequest.setCategoryId(1L);
        testProjectRequest.setYear("2024");
        testProjectRequest.setFeatured(false);
    }

    @Test
    @DisplayName("GetAllProjects should return all projects")
    void testGetAllProjects() {
        // Given
        List<Project> projects = Arrays.asList(testProject);
        when(projectRepository.findAll()).thenReturn(projects);
        when(mapper.toProjectDto(testProject)).thenReturn(testProjectDto);

        // When
        List<ProjectDto> result = projectService.getAllProjects();

        // Then
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getTitle()).isEqualTo("Test Project");
        verify(projectRepository).findAll();
        verify(mapper).toProjectDto(testProject);
    }

    @Test
    @DisplayName("GetProjects should return all projects when no filters")
    void testGetProjectsNoFilters() {
        // Given
        List<Project> projects = Arrays.asList(testProject);
        when(projectRepository.findAll()).thenReturn(projects);
        when(mapper.toProjectDto(testProject)).thenReturn(testProjectDto);

        // When
        List<ProjectDto> result = projectService.getProjects(null, null);

        // Then
        assertThat(result).hasSize(1);
        verify(projectRepository).findAll();
    }

    @Test
    @DisplayName("GetProjects should filter by category")
    void testGetProjectsByCategory() {
        // Given
        List<Project> projects = Arrays.asList(testProject);
        when(projectRepository.findByCategoryAndFeatured("web-development", null)).thenReturn(projects);
        when(mapper.toProjectDto(testProject)).thenReturn(testProjectDto);

        // When
        List<ProjectDto> result = projectService.getProjects("web-development", null);

        // Then
        assertThat(result).hasSize(1);
        verify(projectRepository).findByCategoryAndFeatured("web-development", null);
    }

    @Test
    @DisplayName("GetProjects should filter by featured")
    void testGetProjectsByFeatured() {
        // Given
        List<Project> projects = Arrays.asList(testProject);
        when(projectRepository.findByCategoryAndFeatured(null, true)).thenReturn(projects);
        when(mapper.toProjectDto(testProject)).thenReturn(testProjectDto);

        // When
        List<ProjectDto> result = projectService.getProjects(null, true);

        // Then
        assertThat(result).hasSize(1);
        verify(projectRepository).findByCategoryAndFeatured(null, true);
    }

    @Test
    @DisplayName("GetProjectById should return project when found")
    void testGetProjectByIdSuccess() {
        // Given
        when(projectRepository.findById(1L)).thenReturn(Optional.of(testProject));
        when(mapper.toProjectDto(testProject)).thenReturn(testProjectDto);

        // When
        ProjectDto result = projectService.getProjectById(1L);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getTitle()).isEqualTo("Test Project");
        verify(projectRepository).findById(1L);
    }

    @Test
    @DisplayName("GetProjectById should throw exception when not found")
    void testGetProjectByIdNotFound() {
        // Given
        when(projectRepository.findById(999L)).thenReturn(Optional.empty());

        // When/Then
        assertThatThrownBy(() -> projectService.getProjectById(999L))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Project not found");
        verify(projectRepository).findById(999L);
    }

    @Test
    @DisplayName("CreateProject should create and return project")
    void testCreateProject() {
        // Given
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(testCategory));
        when(mapper.toProject(eq(testProjectRequest), eq(testCategory))).thenReturn(testProject);
        when(projectRepository.save(testProject)).thenReturn(testProject);
        when(mapper.toProjectDto(testProject)).thenReturn(testProjectDto);

        // When
        ProjectDto result = projectService.createProject(testProjectRequest);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getTitle()).isEqualTo("Test Project");
        verify(categoryRepository).findById(1L);
        verify(projectRepository).save(testProject);
    }

    @Test
    @DisplayName("CreateProject should throw exception when category not found")
    void testCreateProjectCategoryNotFound() {
        // Given
        when(categoryRepository.findById(999L)).thenReturn(Optional.empty());

        // When/Then
        assertThatThrownBy(() -> projectService.createProject(testProjectRequest))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Category not found");
        verify(categoryRepository).findById(999L);
        verify(projectRepository, never()).save(any());
    }

    @Test
    @DisplayName("UpdateProject should update and return project")
    void testUpdateProject() {
        // Given
        ProjectRequest updateRequest = new ProjectRequest();
        updateRequest.setTitle("Updated Project");
        updateRequest.setCategoryId(1L);
        updateRequest.setYear("2025");

        when(projectRepository.findById(1L)).thenReturn(Optional.of(testProject));
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(testCategory));
        when(projectRepository.save(any(Project.class))).thenReturn(testProject);
        when(mapper.toProjectDto(any(Project.class))).thenReturn(testProjectDto);

        // When
        ProjectDto result = projectService.updateProject(1L, updateRequest);

        // Then
        assertThat(result).isNotNull();
        verify(projectRepository).findById(1L);
        verify(categoryRepository).findById(1L);
        verify(projectRepository).save(any(Project.class));
    }

    @Test
    @DisplayName("UpdateProject should throw exception when project not found")
    void testUpdateProjectNotFound() {
        // Given
        when(projectRepository.findById(999L)).thenReturn(Optional.empty());

        // When/Then
        assertThatThrownBy(() -> projectService.updateProject(999L, testProjectRequest))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Project not found");
        verify(projectRepository).findById(999L);
        verify(projectRepository, never()).save(any());
    }

    @Test
    @DisplayName("DeleteProject should delete project")
    void testDeleteProject() {
        // Given
        when(projectRepository.findById(1L)).thenReturn(Optional.of(testProject));
        doNothing().when(projectRepository).delete(testProject);

        // When
        projectService.deleteProject(1L);

        // Then
        verify(projectRepository).findById(1L);
        verify(projectRepository).delete(testProject);
    }

    @Test
    @DisplayName("DeleteProject should throw exception when project not found")
    void testDeleteProjectNotFound() {
        // Given
        when(projectRepository.findById(999L)).thenReturn(Optional.empty());

        // When/Then
        assertThatThrownBy(() -> projectService.deleteProject(999L))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Project not found");
        verify(projectRepository).findById(999L);
        verify(projectRepository, never()).delete(any());
    }
}

