package com.radian1001.projects.Lovable_clone.dto.member;

import com.radian1001.projects.Lovable_clone.enums.ProjectRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.NoArgsConstructor;

/**
 * Request payload used to invite a new member into a project.
 *
 * @param email email of the user who should receive the membership invitation
 * @param projectRole role that determines what permissions the invited user will have
 *
 * TODO:
 * Add invitation message or expiry support if member onboarding becomes richer.
 */
public record InviteMemberRequest(
       @Email @NotBlank String email,
       @NotNull ProjectRole projectRole
) {
}
