
package com.smartkeep.category.dto;

import com.smartkeep.category.Category;

import java.time.Instant;
import java.util.UUID;

public record CategoryResponse(

        UUID id,
        String name,
        String slug,
        String description,
        boolean system,
        Instant createdAt

) {

    public static CategoryResponse from(Category category) {

        return new CategoryResponse(
                category.getId(),
                category.getName(),
                category.getSlug(),
                category.getDescription(),
                category.isSystem(),
                category.getCreatedAt()
        );
    }
}

