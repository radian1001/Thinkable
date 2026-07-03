package com.radian1001.projects.Lovable_clone.entity;

import jakarta.persistence.Entity;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;


/**
 * Represents one file tracked under a project.
 *
 * TODO:
 * Align path and object-key naming with the final storage provider abstraction.
 */
@Getter
@Setter
@FieldDefaults(level= AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProjectFile {

    // Unique identifier for each file
    // Used as Primary Key in DB
    // Helps to uniquely identify a file record
    Long id;

    // Reference to the Project this file belongs to
    // Establishes relationship: Many files -> One project
    // Used for fetching all files of a project
    Project project;

    // Actual file path (could be local path or cloud URL)
    // Example: /uploads/project1/file.png OR S3 URL
    // Used when retrieving or downloading the file
    String path;

    // Key used for object storage (like AWS S3, MinIO, etc.)
    // This is usually the internal storage reference
    // Example: "project-123/file-xyz.png"
    // Helps in efficient storage & retrieval from cloud
    String miniObjectKey;

    // Timestamp when file was created/uploaded
    // Useful for auditing and sorting files
    Instant createdAt;

    // Timestamp when file was last updated
    // Helps track modifications
    Instant updatedAt;

    // User who created/uploaded the file
    // Establishes: Many files -> One user (creator)
    // Useful for audit logs and ownership tracking
    User createdBy;

    // User who last updated the file
    // Helps track who made the latest change
    // Important for collaboration systems
    User updatedBy;
}
