package com.jechavarria.personal_finance.services;

import com.jechavarria.personal_finance.models.dtos.CategoryRequest;
import com.jechavarria.personal_finance.models.dtos.CategoryResponse;
import com.jechavarria.personal_finance.models.entities.Category;
import com.jechavarria.personal_finance.models.mappers.CategoryMapper;
import com.jechavarria.personal_finance.repositories.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Transactional
    public CategoryResponse createCategory(CategoryRequest request, Long userId) {
        if (categoryRepository.existsByNameAndUserId(request.getName(), userId)) {
            throw new RuntimeException("Ya existe una categoría con este nombre");
        }

        Category category = categoryMapper.toEntity(request, userId);
        category = categoryRepository.save(category);

        return categoryMapper.toResponse(category);
    }

    public List<CategoryResponse> getAllCategories(Long userId) {
        return categoryRepository.findByUserId(userId)
                .stream()
                .map(categoryMapper::toResponse)
                .collect(Collectors.toList());
    }

    public CategoryResponse getCategoryById(Long id, Long userId) {
        Category category = categoryRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
        return categoryMapper.toResponse(category);
    }

    @Transactional
    public CategoryResponse updateCategory(Long id, CategoryRequest request, Long userId) {
        Category category = categoryRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));

        if (!category.getName().equals(request.getName()) && 
            categoryRepository.existsByNameAndUserId(request.getName(), userId)) {
            throw new RuntimeException("Ya existe una categoría con este nombre");
        }

        categoryMapper.updateEntityFromRequest(category, request);
        category = categoryRepository.save(category);

        return categoryMapper.toResponse(category);
    }

    @Transactional
    public void deleteCategory(Long id, Long userId) {
        Category category = categoryRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
        categoryRepository.delete(category);
    }
}

