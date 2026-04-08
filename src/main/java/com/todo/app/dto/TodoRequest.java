package com.todo.app.dto;

import com.todo.app.model.Priority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * MODEL LAYER — Inbound DTO for creating/updating Todo items.
 * Validated using Jakarta Bean Validation annotations.
 */
public class TodoRequest {

    @NotBlank(message = "Title is required")
    @Size(min = 1, max = 255, message = "Title must be between 1 and 255 characters")
    private String title;

    @Size(max = 1000, message = "Description must not exceed 1000 characters")
    private String description;

    private Boolean completed;

    private Priority priority;

    // ─── Constructors ────────────────────────────────────

    public TodoRequest() {
    }

    public TodoRequest(String title, String description, Boolean completed, Priority priority) {
        this.title = title;
        this.description = description;
        this.completed = completed;
        this.priority = priority;
    }

    // ─── Getters & Setters ───────────────────────────────

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getCompleted() {
        return completed;
    }

    public void setCompleted(Boolean completed) {
        this.completed = completed;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }
}
