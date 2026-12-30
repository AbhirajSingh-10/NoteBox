package com.smartkeep.entry;

import org.springframework.data.jpa.repository.JpaRepository;
import com.smartkeep.entry.enums.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface EntryRepository
        extends JpaRepository<Entry, UUID> {

    List<Entry> findAllByUser_Id(UUID userId);

    List<Entry> findAllByUser_IdAndStatus(
            UUID userId,
            EntryStatus status
    );

    Optional<Entry> findByIdAndUser_Id(
            UUID entryId,
            UUID userId
    );
}