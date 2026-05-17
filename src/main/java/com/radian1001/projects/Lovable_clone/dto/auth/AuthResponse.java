package com.radian1001.projects.Lovable_clone.dto.auth;

/**
 * Response returned after a successful authentication operation.
 *
 * @param Token authentication token used by the client to authorize later requests
 * @param profileResponse user profile payload returned along with the token for client bootstrap
 *
 * TODO:
 * Rename {@code Token} to {@code token} for Java naming consistency if the API contract allows it.
 */
public record AuthResponse(
        String Token,
        ProfileResponse profileResponse
) {
}
