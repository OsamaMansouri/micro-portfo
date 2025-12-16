package com.portfolio.portfolio_service.service;

import com.portfolio.portfolio_service.dto.CategoryDto;
import com.portfolio.portfolio_service.dto.CategoryRequest;
import com.portfolio.portfolio_service.entity.Category;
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
@DisplayName("CategoryService Unit Tests")
class CategoryServiceTest {

    @Mock
    private CategoryRepository categoryRepository;

    @Mock
    private ProjectRepository projectRepository;

    @Mock
    private PortfolioMapper mapper;

    @InjectMocks
    private CategoryService categoryService;

    private Category testCategory;
    private CategoryDto testCategoryDto;
    private CategoryRequest testCategoryRequest;

    @BeforeEach
    void setUp() {
        testCategory = new Category();
        testCategory.setId(1L);
        testCategory.setName("Web Development");
        testCategory.setSlug("web-development");
        testCategory.setDescription("Web development projects");

        testCategoryDto = new CategoryDto();
        testCategoryDto.setId(1L);
        testCategoryDto.setName("Web Development");
        testCategoryDto.setSlug("web-development");
        testCategoryDto.setDescription("Web development projects");

        testCategoryRequest = new CategoryRequest();
        testCategoryRequest.setName("Web Development");
        testCategoryRequest.setSlug("web-development");
        testCategoryRequest.setDescription("Web development projects");
    }

    @Test
    @DisplayName("GetAllCategories should return all categories")
    void testGetAllCategories() {
        // Given
        List<Category> categories = Arrays.asList(testCategory);
        when(categoryRepository.findAll()).thenReturn(categories);
        when(mapper.toCategoryDto(testCategory)).thenReturn(testCategoryDto);

        // When
        List<CategoryDto> result = categoryService.getAllCategories();

        // Then
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Web Development");
        verify(categoryRepository).findAll();
        verify(mapper).toCategoryDto(testCategory);
    }

    @Test
    @DisplayName("GetCategoryById should return category when found")
    void testGetCategoryByIdSuccess() {
        // Given
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(testCategory));
        when(mapper.toCategoryDto(testCategory)).thenReturn(testCategoryDto);

        // When
        CategoryDto result = categoryService.getCategoryById(1L);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("Web Development");
        verify(categoryRepository).findById(1L);
    }

    @Test
    @DisplayName("GetCategoryById should throw exception when not found")
    void testGetCategoryByIdNotFound() {
        // Given
        when(categoryRepository.findById(999L)).thenReturn(Optional.empty());

        // When/Then
        assertThatThrownBy(() -> categoryService.getCategoryById(999L))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Category not found");
        verify(categoryRepository).findById(999L);
    }

    @Test
    @DisplayName("CreateCategory should create and return category")
    void testCreateCategory() {
        // Given
        when(categoryRepository.existsBySlug("web-development")).thenReturn(false);
        when(mapper.toCategory(testCategoryRequest)).thenReturn(testCategory);
        when(categoryRepository.save(testCategory)).thenReturn(testCategory);
        when(mapper.toCategoryDto(testCategory)).thenReturn(testCategoryDto);

        // When
        CategoryDto result = categoryService.createCategory(testCategoryRequest);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("Web Development");
        verify(categoryRepository).existsBySlug("web-development");
        verify(categoryRepository).save(testCategory);
    }

    @Test
    @DisplayName("CreateCategory should throw exception when slug already exists")
    void testCreateCategorySlugExists() {
        // Given
        when(categoryRepository.existsBySlug("web-development")).thenReturn(true);

        // When/Then
        assertThatThrownBy(() -> categoryService.createCategory(testCategoryRequest))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Category with slug already exists");
        verify(categoryRepository).existsBySlug("web-development");
        verify(categoryRepository, never()).save(any());
    }

    @Test
    @DisplayName("UpdateCategory should update and return category")
    void testUpdateCategory() {
        // Given
        CategoryRequest updateRequest = new CategoryRequest();
        updateRequest.setName("Updated Category");
        updateRequest.setSlug("web-development");
        updateRequest.setDescription("Updated description");

        when(categoryRepository.findById(1L)).thenReturn(Optional.of(testCategory));
        when(categoryRepository.existsBySlug("web-development")).thenReturn(false);
        when(categoryRepository.save(any(Category.class))).thenReturn(testCategory);
        when(mapper.toCategoryDto(any(Category.class))).thenReturn(testCategoryDto);

        // When
        CategoryDto result = categoryService.updateCategory(1L, updateRequest);

        // Then
        assertThat(result).isNotNull();
        verify(categoryRepository).findById(1L);
        verify(categoryRepository).save(any(Category.class));
    }

    @Test
    @DisplayName("UpdateCategory should throw exception when category not found")
    void testUpdateCategoryNotFound() {
        // Given
        when(categoryRepository.findById(999L)).thenReturn(Optional.empty());

        // When/Then
        assertThatThrownBy(() -> categoryService.updateCategory(999L, testCategoryRequest))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Category not found");
        verify(categoryRepository).findById(999L);
        verify(categoryRepository, never()).save(any());
    }

    @Test
    @DisplayName("UpdateCategory should throw exception when new slug already exists")
    void testUpdateCategorySlugExists() {
        // Given
        CategoryRequest updateRequest = new CategoryRequest();
        updateRequest.setSlug("existing-slug");

        when(categoryRepository.findById(1L)).thenReturn(Optional.of(testCategory));
        when(categoryRepository.existsBySlug("existing-slug")).thenReturn(true);

        // When/Then
        assertThatThrownBy(() -> categoryService.updateCategory(1L, updateRequest))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Category with slug already exists");
        verify(categoryRepository).findById(1L);
        verify(categoryRepository).existsBySlug("existing-slug");
    }

    @Test
    @DisplayName("DeleteCategory should delete category")
    void testDeleteCategory() {
        // Given
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(testCategory));
        when(projectRepository.existsByCategoryId(1L)).thenReturn(false);
        doNothing().when(categoryRepository).delete(testCategory);

        // When
        categoryService.deleteCategory(1L);

        // Then
        verify(categoryRepository).findById(1L);
        verify(projectRepository).existsByCategoryId(1L);
        verify(categoryRepository).delete(testCategory);
    }

    @Test
    @DisplayName("DeleteCategory should throw exception when category not found")
    void testDeleteCategoryNotFound() {
        // Given
        when(categoryRepository.findById(999L)).thenReturn(Optional.empty());

        // When/Then
        assertThatThrownBy(() -> categoryService.deleteCategory(999L))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Category not found");
        verify(categoryRepository).findById(999L);
        verify(categoryRepository, never()).delete(any());
    }

    @Test
    @DisplayName("DeleteCategory should throw exception when category has projects")
    void testDeleteCategoryWithProjects() {
        // Given
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(testCategory));
        when(projectRepository.existsByCategoryId(1L)).thenReturn(true);

        // When/Then
        assertThatThrownBy(() -> categoryService.deleteCategory(1L))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Cannot delete category with existing projects");
        verify(categoryRepository).findById(1L);
        verify(projectRepository).existsByCategoryId(1L);
        verify(categoryRepository, never()).delete(any());
    }
}

