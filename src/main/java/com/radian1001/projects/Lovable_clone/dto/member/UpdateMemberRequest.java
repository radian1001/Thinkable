package com.radian1001.projects.Lovable_clone.dto.member;

import com.radian1001.projects.Lovable_clone.enums.ProjectRole;
import jakarta.validation.constraints.NotNull;

/**
 * Request payload used to change an existing member's role.
 *
 * @param role new role to assign to the project member
 *
 * TODO:
 * Extend this payload if membership status changes are handled by the same endpoint.
 */
public record UpdateMemberRequest(
       @NotNull ProjectRole role
) {}
