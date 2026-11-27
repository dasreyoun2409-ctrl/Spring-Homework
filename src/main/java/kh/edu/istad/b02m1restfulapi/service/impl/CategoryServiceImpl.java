package kh.edu.istad.b02m1restfulapi.service.impl;

import kh.edu.istad.b02m1restfulapi.dto.CategoryCreateRequest;
import kh.edu.istad.b02m1restfulapi.dto.CategoryResponse;
import kh.edu.istad.b02m1restfulapi.model.Category;
import kh.edu.istad.b02m1restfulapi.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CategoryServiceImpl {

    private final CategoryRepository categoryRepository;

    public CategoryResponse create(CategoryCreateRequest request) {
        Category category = new Category();
        category.setName(request.name());
        category.setIcon(request.icon());

        Category savedCategory = categoryRepository.save(category);
        log.info("After saving category: {}", savedCategory.getId());

        return CategoryResponse.builder()
                .id(savedCategory.getId())
                .name(savedCategory.getName())
                .icon(savedCategory.getIcon())
                .build();
    }

    public List<CategoryResponse> getAll() {
        return categoryRepository.findAll()
                .stream()
                .map(category -> CategoryResponse.builder()
                        .id(category.getId())
                        .name(category.getName())
                        .icon(category.getIcon())
                        .build())
                .toList();
    }

    public CategoryResponse getById(Integer id) {
        return categoryRepository.findById(id)
                .map(category -> CategoryResponse.builder()
                        .id(category.getId())
                        .name(category.getName())
                        .icon(category.getIcon())
                        .build())
                .orElse(null);
    }

    public void deleteById(Integer id) {
        categoryRepository.deleteById(id);
    }
}