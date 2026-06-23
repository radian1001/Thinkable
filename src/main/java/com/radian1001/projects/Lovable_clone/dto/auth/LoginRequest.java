package com.radian1001.projects.Lovable_clone.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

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
        @Email @NotBlank String email,
       @Size(min=4) String password
) {
}
