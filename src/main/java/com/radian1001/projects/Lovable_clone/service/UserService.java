package com.radian1001.projects.Lovable_clone.service;

import com.radian1001.projects.Lovable_clone.dto.auth.ProfileResponse;

/**
 * User service contract for current-user profile operations.
 *
 * Why this class exists:
 * It isolates user-related read logic from the controller layer.
 *
 * Where it is used:
 * Injected into {@code AuthController} for the {@code /me} endpoint.
 *
 * TODO:
 * Add an implementation that reads the authenticated user from security context.
 */
public interface UserService {
    /**
     * Returns the profile for the given user id.
     *
     * Where it is used:
     * Called by {@code AuthController.getProfile()}.
     */
    ProfileResponse getProfile(Long userId);
}
