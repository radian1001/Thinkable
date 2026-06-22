package com.radian1001.projects.Lovable_clone.entity;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import lombok.*;
import lombok.experimental.FieldDefaults;

/**
 * Composite key used to uniquely identify a project membership row.
 *
 * TODO:
 * Add equals/hashCode and embeddable configuration before using this with JPA.
 */
@Getter
@Setter
@FieldDefaults(level= AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Embeddable
public class ProjectMemberId {
    // Stores the owning project id so one membership can be tied to a single project.
    Long projectId;

    // Stores the member user id so one membership can be tied to a single user.
    Long userId;
}
