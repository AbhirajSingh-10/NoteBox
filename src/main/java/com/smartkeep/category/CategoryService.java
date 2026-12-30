package com.smartkeep.category;

import com.smartkeep.category.dto.CreateCategoryRequest;
import com.smartkeep.common.exception.DuplicateResourceException;
import com.smartkeep.common.exception.InvalidRequestException;
import com.smartkeep.common.exception.ResourceNotFoundException;
import com.smartkeep.user.User;
import com.smartkeep.user.UserRepository;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Service
@Transactional
public class CategoryService {

    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public CategoryService(UserRepository userRepository, CategoryRepository categoryRepository) {
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
    }

    public Category createCategory(
            UUID userId,
            CreateCategoryRequest request
    ){
        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        String slug = generateSlug(request.name());

        if(slug.isBlank()){
            throw new InvalidRequestException("Category name must contain letters or numbers");
        }

        if (categoryRepository.existsByUser_IdAndSlug(userId, slug)) {
            throw new DuplicateResourceException(
                    "Category already exists");
        }

        Category category = new Category();

        category.setUser(user);
        category.setName(request.name().trim());
        category.setSlug(slug);
        category.setDescription(request.description());
        category.setSystem(false);

        return categoryRepository.save(category);
    }

    public void initializeDefaultCategories(User user) {

        List<String> defaultCategories = List.of(
                "Thoughts",
                "To-Do",
                "Tasks",
                "Ideas",
                "Goals",
                "Learning",
                "Meetings & Reminders",
                "Journal",
                "References"
        );

        List<Category> categories = defaultCategories
                .stream()
                .map(name -> {

                    Category category = new Category();

                    category.setUser(user);
                    category.setName(name);
                    category.setSlug(generateSlug(name));
                    category.setSystem(true);

                    return category;
                })
                .toList();

        categoryRepository.saveAll(categories);
    }

    @Transactional(readOnly = true)
    public List<Category> getUserCategories(UUID userId) {
        return categoryRepository.findAllByUser_Id(userId);
    }

    private String generateSlug(String name) {
        return name.trim()
                .toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("(^-|-$)", "");
    }
}
