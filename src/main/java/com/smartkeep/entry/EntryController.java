
package com.smartkeep.entry;

import com.smartkeep.entry.dto.CreateEntryRequest;
import com.smartkeep.entry.dto.EntryResponse;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/entries")
public class EntryController {

    private final EntryService entryService;

    public EntryController(EntryService entryService) {
        this.entryService = entryService;
    }

    @PostMapping
    public ResponseEntity<EntryResponse> createEntry(
            @Valid
            @RequestBody
            CreateEntryRequest request,

            Authentication authentication
    ) {
        UUID userId = UUID.fromString(authentication.getName());

        return ResponseEntity.status(HttpStatus.CREATED).body(entryService.createEntry(userId,request));
    }

    @GetMapping
    public List<EntryResponse> getAllEntries(
            Authentication authentication
    ) {
        UUID userId = UUID.fromString(authentication.getName());

        return entryService.getUserEntries(userId);
    }

    @GetMapping("/{entryId}")
    public EntryResponse getEntryById(
            @PathVariable("entryId") UUID entryId,
            Authentication authentication
    ) {
        UUID userId = UUID.fromString(authentication.getName());

        return entryService.getEntryById(userId, entryId);
    }
}

