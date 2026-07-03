package com.radian1001.projects.Lovable_clone.dto.auth;

/**
 * Lightweight user profile returned to the client.
 *
 * @param id internal user id used by the backend to identify the profile owner
 * @param name display name shown in the UI
 *
 * TODO:
 * Keep this payload aligned with the final profile screen requirements.
 */
public record ProfileResponse(
        Long id,
        String name,
        String username
) { }
