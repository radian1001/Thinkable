package com.radian1001.projects.Lovable_clone.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

/**
 * Groups a sequence of AI or user messages under one conversation.
 *
 * TODO:
 * Add persistence annotations and ownership constraints once chat storage is implemented.
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChatSession {



    // Reference to the project where this chat is happening
    // Many chat sessions -> One project
    // Helps group chats under a specific project
    Project project;

    // User who owns or initiated this chat session
    // Many chat sessions -> One user
    // Helps track personal chat history
    User user;

    // Title of the chat session
    // Example: "Bug fixing discussion", "API Design Chat"
    // Useful for UI display and identification
    String title;

    // Timestamp when chat session was created
    // Helps sort chats (recent first)
    Instant createdAt;

    // Timestamp when chat was last updated
    // Updated whenever new message is added
    Instant updatedAt;

    // Soft delete field
    // null -> active chat
    // not null -> deleted chat (hidden but stored)
    Instant deletedAt;
}
