package com.smartkeep.entry.dto;

import com.smartkeep.entry.Entry;
import com.smartkeep.entry.enums.*;

import java.time.Instant;
import java.util.UUID;

public record EntryResponse(

        UUID id,
        String title,
        String originalText,
        EntryType entryType,
        EntryStatus status,
        TaskStatus taskStatus,
        Priority priority,
        PrivacyLevel privacyLevel,
        UUID categoryId,
        Instant dueDate,
        boolean pinned,
        Instant createdAt,
        Instant updatedAt

) {

    public static EntryResponse from(Entry entry) {

        return new EntryResponse(
                entry.getId(),
                entry.getTitle(),
                entry.getOriginalText(),
                entry.getEntryType(),
                entry.getStatus(),
                entry.getTaskStatus(),
                entry.getPriority(),
                entry.getPrivacyLevel(),
                entry.getCategory() == null
                        ? null
                        : entry.getCategory().getId(),
                entry.getDueDate(),
                entry.isPinned(),
                entry.getCreatedAt(),
                entry.getUpdatedAt()
        );
    }
}
