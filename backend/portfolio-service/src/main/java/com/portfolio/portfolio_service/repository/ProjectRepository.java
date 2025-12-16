package com.portfolio.portfolio_service.repository;

import com.portfolio.portfolio_service.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    List<Project> findByCategorySlug(String categorySlug);
    List<Project> findByFeaturedTrue();
    
    @Query("SELECT p FROM Project p LEFT JOIN FETCH p.category WHERE (:categorySlug IS NULL OR p.category.slug = :categorySlug) AND (:featured IS NULL OR p.featured = :featured) ORDER BY p.featured DESC, p.createdAt DESC")
    List<Project> findByCategoryAndFeatured(@Param("categorySlug") String categorySlug, @Param("featured") Boolean featured);
    
    boolean existsByCategoryId(Long categoryId);
}

