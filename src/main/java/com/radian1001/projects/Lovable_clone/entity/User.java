package com.radian1001.projects.Lovable_clone.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

/**
 * Stores the core account information for one application user.
 *
 * TODO:
 * Add audit callbacks or a base entity strategy if timestamp management becomes shared.
 */

@Getter
@Setter
@Table(name = "users") // better to explicitly define table name
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {

    // Unique identifier for each user
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // User email (should be unique across the system)
    @Column(nullable = false, unique = true)
    private String email;

    // Encrypted password (never store plain text passwords)
    @Column(nullable = false)
    private String password;

    // Profile image URL (optional)
    private String avatarUrl;

    // Timestamp when the user was created
    @CreationTimestamp
    private Instant createdAt;

    // Timestamp when the user was last updated
    @UpdateTimestamp
    private Instant updatedAt;

    // Soft delete timestamp (null = active user)
    private Instant deletedAt;
}
