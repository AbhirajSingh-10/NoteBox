package com.smartkeep.entry;

import com.smartkeep.common.exception.ResourceNotFoundException;
import com.smartkeep.entry.dto.CreateEntryRequest;
import com.smartkeep.entry.dto.EntryResponse;
import com.smartkeep.entry.enums.*;

import com.smartkeep.user.User;
import com.smartkeep.user.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class EntryService {

    private final EntryRepository entryRepository;
    private final UserRepository userRepository;

    public EntryService(
            EntryRepository entryRepository,
            UserRepository userRepository
    ) {
        this.entryRepository = entryRepository;
        this.userRepository = userRepository;
    }

    // Create a new entry
    public EntryResponse createEntry(
            UUID userId,
            CreateEntryRequest request
    ) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User Not found"));

        Entry entry = new Entry();

        entry.setUser(user);
        entry.setOriginalText(request.originalText().trim());

        // Initial default values
        entry.setStatus(EntryStatus.INBOX);
        entry.setTaskStatus(TaskStatus.OPEN);
        entry.setPriority(Priority.MEDIUM);
        entry.setPrivacyLevel(PrivacyLevel.NORMAL);

        Entry savedEntry = entryRepository.save(entry);

        return EntryResponse.from(savedEntry);
    }

    // Retrieve all entries of a user
    @Transactional(readOnly = true)
    public List<EntryResponse> getUserEntries(UUID userId) {

        return entryRepository.findAllByUser_Id(userId)
                .stream()
                .map(EntryResponse::from)
                .toList();
    }

    // Retrieve a particular entry
    @Transactional(readOnly = true)
    public EntryResponse getEntryById(
            UUID userId,
            UUID entryId
    ) {

        Entry entry = entryRepository
                .findByIdAndUser_Id(entryId, userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Entry not found"));

        return EntryResponse.from(entry);
    }
}
