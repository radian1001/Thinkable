package com.radian1001.projects.Lovable_clone.dto.auth;

/**
 * Request payload used to create a new user account.
 *
 * @param email unique email that will identify the new account
 * @param name display name to store for the user profile
 * @param password raw password that will later be hashed before persistence
 *
 * TODO:
 * Add bean validation and password-strength checks once validation is wired in.
 */
public record SignupRequest(
        String email,
        String name,
        String password
) {
}
