package com.radian1001.projects.Lovable_clone.dto.project;

import java.time.Instant;

/**
 * Compact project payload used for list screens.
 *
 * @param id unique project id used to open or query the project
 * @param name project name shown in the dashboard
 * @param createdAt timestamp used for sorting or display in project lists
 * @param updatedAt timestamp used to show recent activity
 *
 * TODO:
 * Add thumbnail or status fields if the dashboard later needs richer cards.
 */
public record ProjectSummaryRecord(
        Long id,
        String name,
        Instant createdAt,
        Instant updatedAt
) {
}
