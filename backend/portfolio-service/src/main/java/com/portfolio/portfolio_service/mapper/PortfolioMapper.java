package com.portfolio.portfolio_service.mapper;

import com.portfolio.portfolio_service.dto.*;
import com.portfolio.portfolio_service.entity.Category;
import com.portfolio.portfolio_service.entity.Certificate;
import com.portfolio.portfolio_service.entity.Project;
import org.springframework.stereotype.Component;

@Component
public class PortfolioMapper {
    
    public CategoryDto toCategoryDto(Category category) {
        if (category == null) return null;
        return new CategoryDto(
            category.getId(),
            category.getName(),
            category.getSlug(),
            category.getDescription()
        );
    }
    
    public Category toCategory(CategoryRequest request) {
        if (request == null) return null;
        Category category = new Category();
        category.setName(request.getName());
        category.setSlug(request.getSlug());
        category.setDescription(request.getDescription());
        return category;
    }
    
    public ProjectDto toProjectDto(Project project) {
        if (project == null) return null;
        // Return category as String (name) to match frontend structure
        String categoryName = project.getCategory() != null ? project.getCategory().getName() : null;
        return new ProjectDto(
            project.getId(),
            project.getTitle(),
            categoryName,
            project.getYear(),
            project.getDescription(),
            project.getHighlights(),
            project.getColor(),
            project.getUrl()
        );
    }
    
    public Project toProject(ProjectRequest request, Category category) {
        if (request == null) return null;
        Project project = new Project();
        project.setTitle(request.getTitle());
        project.setCategory(category);
        project.setYear(request.getYear());
        project.setDescription(request.getDescription());
        project.setHighlights(request.getHighlights() != null ? request.getHighlights() : new java.util.ArrayList<>());
        project.setColor(request.getColor());
        project.setUrl(request.getUrl());
        project.setImageUrl(request.getImageUrl());
        project.setFeatured(request.getFeatured() != null ? request.getFeatured() : false);
        return project;
    }
    
    public CertificateDto toCertificateDto(Certificate certificate) {
        if (certificate == null) return null;
        return new CertificateDto(
            certificate.getId(),
            certificate.getName(),
            certificate.getIssuer(),
            certificate.getDate(),
            certificate.getBadge(),
            certificate.getCategory()
            // credentialUrl not included to match frontend
        );
    }
    
    public Certificate toCertificate(CertificateRequest request) {
        if (request == null) return null;
        Certificate certificate = new Certificate();
        certificate.setName(request.getName());
        certificate.setIssuer(request.getIssuer());
        certificate.setDate(request.getDate());
        certificate.setBadge(request.getBadge());
        certificate.setCategory(request.getCategory());
        certificate.setCredentialUrl(request.getCredentialUrl());
        return certificate;
    }
}

