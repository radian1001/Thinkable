package com.radian1001.projects.Lovable_clone.dto.member;

import com.radian1001.projects.Lovable_clone.enums.ProjectRole;

import java.time.Instant;

/**
 * Member payload returned when listing or updating project members.
 *
 * @param id unique member or user id used to identify the membership entry
 * @param name display name shown in the members list
 * @param avatarUrl optional avatar shown beside the member in the UI
 * @param email email address used to identify the member
 * @param projectRole role that controls the member's permissions inside the project
 * @param invitedAt timestamp used to show when the membership was created or invited
 *
 * TODO:
 * Clarify whether {@code id} represents the user id or the membership id.
 */
public record MemberResponse(
        Long id,
        String name,
        String avatarUrl,
        String email,
        ProjectRole projectRole,
        Instant invitedAt
) {
}
