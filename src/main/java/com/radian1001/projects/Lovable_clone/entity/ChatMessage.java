package com.radian1001.projects.Lovable_clone.entity;

import com.radian1001.projects.Lovable_clone.enums.MessageRole;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

/**
 * Represents one message inside a chat session.
 *
 * TODO:
 * Add persistence annotations and decide whether tool call payloads stay as raw JSON.
 */
@Getter
@Setter
@FieldDefaults(level= AccessLevel.PRIVATE)

@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChatMessage {

    // Unique identifier for each message
    // Required because one chat session contains multiple messages

    Long id;

    // Reference to the chat session this message belongs to
    // Many messages -> One chat session
    // Helps group messages into a conversation
    ChatSession chatSession;

    // Actual message content
    // Can be user input, AI response, or system message
    String content;

    // JSON string storing tool calls made by AI
    // Example: [{"tool":"search","args":{...}}]
    // Useful for debugging, auditing, and replaying AI actions
    String toolCalls;

    // Number of tokens consumed for this message
    // Important for:
    // - Cost calculation (LLM usage)
    // - Rate limiting
    // - Analytics
    Integer tokenUsed;

    // Timestamp when the message was created
    // Used for ordering messages in chat
    @CreationTimestamp
    Instant createdAt;

    // Defines who sent the message
    // Example: USER, AI, SYSTEM
    // Critical for rendering UI correctly
    MessageRole messageRole;
}
