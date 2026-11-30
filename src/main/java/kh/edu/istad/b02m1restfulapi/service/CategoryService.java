package kh.edu.istad.b02m1restfulapi.service;

import kh.edu.istad.b02m1restfulapi.dto.CategoryCreateRequest;
import kh.edu.istad.b02m1restfulapi.dto.CategoryResponse;

import java.util.List;

public interface CategoryService {

    CategoryResponse create(CategoryCreateRequest request);

    List<CategoryResponse> getAll();

    CategoryResponse getById(Integer id);

    void deleteById(Integer id);
}