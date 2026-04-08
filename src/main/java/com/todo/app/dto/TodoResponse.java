package com.todo.app.dto;

import com.todo.app.model.Priority;
import java.time.LocalDateTime;

/**
 * MODEL LAYER — Outbound DTO using Java 21 record for immutability.
 * This is what clients receive from the API — never expose the raw Entity.
 */
public record TodoResponse(
        Long id,
        String title,
        String description,
        boolean completed,
        Priority priority,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
