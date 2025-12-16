package com.portfolio.portfolio_service.service;

import com.portfolio.portfolio_service.dto.ProjectDto;
import com.portfolio.portfolio_service.dto.ProjectRequest;
import com.portfolio.portfolio_service.entity.Category;
import com.portfolio.portfolio_service.entity.Project;
import com.portfolio.portfolio_service.mapper.PortfolioMapper;
import com.portfolio.portfolio_service.repository.CategoryRepository;
import com.portfolio.portfolio_service.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProjectService {
    
    private final ProjectRepository projectRepository;
    private final CategoryRepository categoryRepository;
    private final PortfolioMapper mapper;
    
    @Cacheable(value = "projects", key = "'all'")
    public List<ProjectDto> getAllProjects() {
        return projectRepository.findAll().stream()
                .map(mapper::toProjectDto)
                .collect(Collectors.toList());
    }
    
    public List<ProjectDto> getProjects(String categorySlug, Boolean featured) {
        // If no filters, return all projects
        if (categorySlug == null && featured == null) {
            return getAllProjects();
        }
        
        // Use query with JOIN FETCH to avoid lazy loading issues
        List<Project> projects = projectRepository.findByCategoryAndFeatured(categorySlug, featured);
        return projects.stream()
                .map(mapper::toProjectDto)
                .collect(Collectors.toList());
    }
    
    public ProjectDto getProjectById(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));
        return mapper.toProjectDto(project);
    }
    
    @Transactional
    @CacheEvict(value = "projects", allEntries = true)
    public ProjectDto createProject(ProjectRequest request) {
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        
        Project project = mapper.toProject(request, category);
        project = projectRepository.save(project);
        return mapper.toProjectDto(project);
    }
    
    @Transactional
    @CacheEvict(value = "projects", allEntries = true)
    public ProjectDto updateProject(Long id, ProjectRequest request) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));
        
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        
        project.setTitle(request.getTitle());
        project.setCategory(category);
        project.setYear(request.getYear());
        project.setDescription(request.getDescription());
        project.setHighlights(request.getHighlights() != null ? request.getHighlights() : new java.util.ArrayList<>());
        project.setColor(request.getColor());
        project.setUrl(request.getUrl());
        project.setImageUrl(request.getImageUrl());
        project.setFeatured(request.getFeatured() != null ? request.getFeatured() : false);
        
        project = projectRepository.save(project);
        return mapper.toProjectDto(project);
    }
    
    @Transactional
    @CacheEvict(value = "projects", allEntries = true)
    public void deleteProject(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));
        projectRepository.delete(project);
    }
}

