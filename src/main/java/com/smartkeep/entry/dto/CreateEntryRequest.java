package com.smartkeep.entry.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateEntryRequest(
        @NotBlank(message = "Entry content cannot be empty")
        @Size(max = 20000, message = "Entry cannot exceed 20000 characters")
        String originalText
) {
}
