package com.smartkeep.user.dto;

import com.smartkeep.user.User;

import java.time.Instant;
import java.util.UUID;

public record UserResponse(

        UUID id,
        String name,
        String email,
        String timezone,
        Instant createdAt

) {

    public static UserResponse from(User user) {

        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getTimezone(),
                user.getCreatedAt().toInstant()
        );
    }
}