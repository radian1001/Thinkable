package com.radian1001.projects.Lovable_clone.dto.auth;

/**
 * Request payload used to authenticate an existing user.
 *
 * @param email unique email used to identify which account is trying to log in
 * @param password raw password supplied by the client for credential validation
 *
 * TODO:
 * Add bean validation annotations when request validation is introduced.
 */
public record LoginRequest(
        String email,
        String password
) {
}
