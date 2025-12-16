package com.portfolio.portfolio_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjectDto {
    private Long id;
    private String title;
    private String category; // String (category name) to match frontend
    private String year;
    private String description;
    private List<String> highlights;
    private String color;
    private String url;
    // imageUrl and featured not in frontend, kept in entity for admin use only
}

