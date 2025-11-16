package com.jechavarria.personal_finance.models.mappers;

import com.jechavarria.personal_finance.models.dtos.CategoryRequest;
import com.jechavarria.personal_finance.models.dtos.CategoryResponse;
import com.jechavarria.personal_finance.models.entities.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public Category toEntity(CategoryRequest request, Long userId) {
        return Category.builder()
                .name(request.getName())
                .description(request.getDescription())
                .userId(userId)
                .build();
    }

    public CategoryResponse toResponse(Category category) {
        return CategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .createdAt(category.getCreatedAt())
                .updatedAt(category.getUpdatedAt())
                .build();
    }

    public void updateEntityFromRequest(Category category, CategoryRequest request) {
        category.setName(request.getName());
        category.setDescription(request.getDescription());
    }
}

