package com.radian1001.projects.Lovable_clone.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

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
       @Email @NotBlank String email,
       @Size(min=1,max=30) String name,
       @Size(min=4) String password
) {
}
