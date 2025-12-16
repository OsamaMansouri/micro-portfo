package com.portfolio.portfolio_service.service;

import com.portfolio.portfolio_service.dto.CategoryDto;
import com.portfolio.portfolio_service.dto.CategoryRequest;
import com.portfolio.portfolio_service.entity.Category;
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
public class CategoryService {
    
    private final CategoryRepository categoryRepository;
    private final ProjectRepository projectRepository;
    private final PortfolioMapper mapper;
    
    @Cacheable(value = "categories", key = "'all'")
    public List<CategoryDto> getAllCategories() {
        return categoryRepository.findAll().stream()
                .map(mapper::toCategoryDto)
                .collect(Collectors.toList());
    }
    
    public CategoryDto getCategoryById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        return mapper.toCategoryDto(category);
    }
    
    @Transactional
    @CacheEvict(value = {"categories", "projects"}, allEntries = true)
    public CategoryDto createCategory(CategoryRequest request) {
        if (categoryRepository.existsBySlug(request.getSlug())) {
            throw new RuntimeException("Category with slug already exists");
        }
        Category category = mapper.toCategory(request);
        category = categoryRepository.save(category);
        return mapper.toCategoryDto(category);
    }
    
    @Transactional
    @CacheEvict(value = {"categories", "projects"}, allEntries = true)
    public CategoryDto updateCategory(Long id, CategoryRequest request) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        
        if (!category.getSlug().equals(request.getSlug()) && categoryRepository.existsBySlug(request.getSlug())) {
            throw new RuntimeException("Category with slug already exists");
        }
        
        category.setName(request.getName());
        category.setSlug(request.getSlug());
        category.setDescription(request.getDescription());
        
        category = categoryRepository.save(category);
        return mapper.toCategoryDto(category);
    }
    
    @Transactional
    @CacheEvict(value = {"categories", "projects"}, allEntries = true)
    public void deleteCategory(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        
        if (projectRepository.existsByCategoryId(id)) {
            throw new RuntimeException("Cannot delete category with existing projects");
        }
        
        categoryRepository.delete(category);
    }
}

