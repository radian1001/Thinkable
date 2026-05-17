package com.radian1001.projects.Lovable_clone.entity;

import com.radian1001.projects.Lovable_clone.enums.ProjectRole;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

/**
 * Represents one user's membership inside a project.
 *
 * TODO:
 * Complete the entity relationship annotations and invitation lifecycle rules.
 */
@Getter
@Setter
@FieldDefaults(level= AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProjectMember {

    // Composite Primary Key (project_id + user_id)
    // This ensures:
    // 1. A user cannot join the same project multiple times
    // 2. Uniquely identifies each membership record
    ProjectMemberId id;

    // Reference to Project
    // One project → many members
    // Represents which project this membership belongs to
    Project project;

    // Reference to User
    // One user → many project memberships
    // Represents which user is part of the project
    User user;

    // Role of the user in the project
    // Example: OWNER, ADMIN, MEMBER, VIEWER
    // Helps in authorization (who can edit/delete/manage)
    ProjectRole projectRole;

    // Timestamp when user was invited to the project
    // Useful for tracking invitations
    Instant invitedAt;

    // Timestamp when user accepted the invitation
    // If null -> invitation pending
    // If not null -> user has joined
    Instant acceptedAt;
}
