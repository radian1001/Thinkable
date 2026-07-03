package com.radian1001.projects.Lovable_clone.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

/**
 * Represents one workspace or app project created inside the platform.
 *
 * TODO:
 * Complete the JPA mapping annotations once persistence rules are finalized.
 */
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "projects",
        indexes = {
          @Index(name="idx_projects_updated_at_desc",columnList = "updated_at DESC,deleted_at"),
                @Index(name="idx_projects_deleted_at",columnList = "deleted_at")
        }
)
public class Project {

    // Unique identifier for the project
    // Acts as Primary Key in database
    @Id  @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    Long id;

    // Name of the project
    // Used for display purposes (UI, search, etc.)
    @Column(nullable = false)  // Name is required for every project
    String name;

//    // Owner of the project
//    // Relationship: Many Projects -> One User
//    // Defines who created / owns this project
//    @ManyToOne
//    @JoinColumn(name = "owner_id", nullable = false)  // Foreign key to User table, not null (every project must have an owner)
//    User owner;

    // Visibility flag
    // true  -> public project (anyone can view)
    // false -> private project (restricted access)
    // Default is false (secure by default)
    Boolean isPublic = false;

    // Timestamp when the project was created
    // Not updatable -> ensures original creation time remains unchanged
    @CreationTimestamp
    Instant createdAt;

    // Timestamp when project was last modified
    // Helps in tracking updates and sorting
    @UpdateTimestamp
    Instant updatedAt;

    // Soft delete field
    // If null -> project is active
    // If not null -> project is "deleted" but still exists in DB
    // Helps avoid permanent data loss

    Instant deletedAt;
}
