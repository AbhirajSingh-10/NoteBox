package com.smartkeep.category;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CategoryRepository
        extends JpaRepository<Category, UUID> {

    List<Category> findAllByUser_Id(UUID userId);

    Optional<Category> findByIdAndUser_Id(
            UUID categoryId,
            UUID userId
    );

    boolean existsByUser_IdAndSlug(
            UUID userId,
            String slug
    );
}

