package com.radian1001.projects.Lovable_clone.entity;

import com.radian1001.projects.Lovable_clone.enums.ProjectRole;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

/**
 * Represents one user's membership inside a project.
 *
 * WHY THIS CLASS EXISTS (Junction Entity Pattern):
 * ------------------------------------------------
 * The real-world relationship between Project and User is Many-to-Many:
 *   - One project can have many users (members)
 *   - One user can be part of many projects
 *
 * Normally @ManyToMany would handle this, but it only generates a simple
 * join table with two columns (project_id, user_id).
 * We need EXTRA fields on this relationship: role, invitedAt, acceptedAt.
 * Those extra fields CANNOT be added to a @ManyToMany join table.
 *
 * So instead, we create this explicit entity (ProjectMember) that sits
 * in the middle and holds two @ManyToOne relationships + extra metadata.
 *
 * Full picture:
 *   Project (1) ──── (Many) ProjectMember (Many) ──── (1) User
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
@Entity
public class ProjectMember {

    // -------------------------------------------------------------------------
    // Composite Primary Key (project_id + user_id)
    // -------------------------------------------------------------------------
    // Instead of a single auto-generated id, we use a composite key made of
    // two foreign keys: projectId + userId (defined inside ProjectMemberId).
    // This ensures:
    // 1. A user CANNOT be added to the same project more than once
    //    (DB will reject duplicate project_id + user_id combinations)
    // 2. Every membership row is uniquely identified by which project
    //    and which user it belongs to
    // @EmbeddedId tells JPA that the primary key is an embedded object
    // (not a simple Long id), and its fields map directly to DB columns.
    @EmbeddedId
    ProjectMemberId id;

    // -------------------------------------------------------------------------
    // Relationship: ProjectMember → Project (@ManyToOne)
    // -------------------------------------------------------------------------
    // Relationship type: Many-to-One (from ProjectMember's perspective)
    //   - ONE project can have MANY ProjectMember rows (many members)
    //   - ONE ProjectMember row belongs to EXACTLY ONE project
    //     (a membership record cannot belong to two projects at once)
    //
    // Why @ManyToOne (not @ManyToMany)?
    //   - @ManyToMany is between Project and User (the two end entities).
    //   - ProjectMember is the junction entity in the MIDDLE.
    //   - Each side of the junction connects to its parent via @ManyToOne.
    //
    // Why @MapsId("projectId") instead of @JoinColumn?
    //   - Normally @ManyToOne needs @JoinColumn to define the FK column.
    //   - But our @EmbeddedId (ProjectMemberId) already has a 'projectId' field.
    //   - @MapsId("projectId") tells JPA: "reuse that existing field as the FK,
    //     do NOT create a new/duplicate column for this relationship."
    //   - This keeps the schema clean — project_id appears only ONCE in the table,
    //     serving both as part of the PK and as the FK to the Project table.
    @ManyToOne
    @MapsId("projectId")
    Project project;

    // -------------------------------------------------------------------------
    // Relationship: ProjectMember → User (@ManyToOne)
    // -------------------------------------------------------------------------
    // Relationship type: Many-to-One (from ProjectMember's perspective)
    //   - ONE user can have MANY ProjectMember rows (member of many projects)
    //   - ONE ProjectMember row belongs to EXACTLY ONE user
    //     (a membership record cannot belong to two users at once)
    //
    // Why @ManyToOne (not @ManyToMany)?
    //   - Same reasoning as above. ProjectMember is the junction entity.
    //   - The Many-to-Many between Project and User is RESOLVED through
    //     this entity using two @ManyToOne relationships.
    //
    // Why @MapsId("userId") instead of @JoinColumn?
    //   - Same reasoning as above. @EmbeddedId already has a 'userId' field.
    //   - @MapsId("userId") reuses that field as the FK to the User table.
    //   - No duplicate column — user_id appears only ONCE in the table,
    //     serving both as part of the PK and as the FK to the User table.
    @ManyToOne
    @MapsId("userId")
    User user;

    // Role of the user in this project
    // Example: OWNER, ADMIN, MEMBER, VIEWER
    // Helps in authorization (who can edit/delete/manage)
    // NOTE: This is one of the key reasons we use a junction entity instead
    // of @ManyToMany — this field cannot be stored in a simple join table.
    ProjectRole projectRole;

    // Timestamp when user was invited to the project
    // Useful for tracking invitation history
    // NOTE: Another reason for junction entity — extra metadata like this
    // cannot exist in a @ManyToMany join table.
    Instant invitedAt;

    // Timestamp when user accepted the invitation
    // If null  → invitation is still pending
    // If not null → user has accepted and joined the project
    Instant acceptedAt;
}
