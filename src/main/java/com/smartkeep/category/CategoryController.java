
package com.smartkeep.category;

import com.smartkeep.category.dto.CreateCategoryRequest;
import com.smartkeep.category.dto.CategoryResponse;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse createCategory(
            @Valid @RequestBody CreateCategoryRequest request,
            Authentication authentication
    ) {
        UUID userId = UUID.fromString(authentication.getName());

        Category category = categoryService.createCategory(
                userId, request
        );

        return CategoryResponse.from(category);
    }

    @GetMapping
    public List<CategoryResponse> getCategories(
            Authentication authentication
    ) {
        UUID userId = UUID.fromString(authentication.getName());

        return categoryService.getUserCategories(userId)
                .stream()
                .map(CategoryResponse::from)
                .toList();
    }
}

