package com.radian1001.projects.Lovable_clone.dto.project;

import com.radian1001.projects.Lovable_clone.dto.auth.ProfileResponse;

import java.time.Instant;

/**
 * Detailed project payload returned to the client.
 *
 * @param id unique project id used by the backend to identify the project
 * @param name project name shown in the UI
 * @param createdAt timestamp used to show when the project was created
 * @param updatedAt timestamp used to show the most recent project change
 * @param owner profile summary of the user who owns the project
 *
 * TODO:
 * Add visibility and member counts if the project details screen needs them.
 */
public record ProjectResponse(
        Long id,
        String name,
        Instant createdAt,
        Instant updatedAt,
        ProfileResponse owner
) {

}
