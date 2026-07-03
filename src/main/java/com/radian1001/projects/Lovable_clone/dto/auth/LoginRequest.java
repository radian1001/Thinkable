package com.radian1001.projects.Lovable_clone.dto.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Request payload used to authenticate an existing user.
 *
 * @param password raw password supplied by the client for credential validation
 *
 * TODO:
 * Add bean validation annotations when request validation is introduced.
 */
public record LoginRequest(
        @NotBlank String username,
       @Size(min=4) String password
) {
}
