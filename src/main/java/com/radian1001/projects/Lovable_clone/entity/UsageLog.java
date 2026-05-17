package com.radian1001.projects.Lovable_clone.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

/**
 * Stores one usage event for analytics, billing, or auditing.
 *
 * TODO:
 * Replace free-form action strings with a controlled type if usage reporting grows.
 */
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UsageLog {

    // Unique identifier for each log entry
    // Primary Key - each action/event is uniquely stored
    @Id
    Long id;

    // Foreign Key to User table (user_id)
    // Many UsageLogs -> One User
    // This tells: "Which user performed this action?"
    // Example: User A triggered AI request
    User user;

    // Foreign Key to Project table (project_id)
    // Many UsageLogs -> One Project
    // This tells: "On which project the action happened?"
    // Example: AI request was made on Project X
    Project project;

    // Type of action performed
    // Example:
    // "CHAT_REQUEST", "FILE_UPLOAD", "PREVIEW_START"
    // Helps in categorizing usage
    String action;

    // Number of tokens consumed for this action
    // Used for:
    // - Cost tracking (LLM billing)
    // - Analytics
    Integer tokenUsed;

    // Duration of action in milliseconds
    // Example: AI response time, preview startup time
    // Helps in performance monitoring
    Integer durationMs;

    // Additional metadata stored as JSON
    // Example:
    // {
    //   "model_used": "gpt-4",
    //   "prompt_used": "Explain this code"
    // }
    // Flexible field for storing extra info without schema change
    String metaData;

    // Timestamp when this log was created
    // Helps in:
    // - Auditing
    // - Time-based analytics
    Instant createdAt;
}
