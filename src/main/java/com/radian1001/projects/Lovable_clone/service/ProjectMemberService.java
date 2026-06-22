package com.radian1001.projects.Lovable_clone.service;

import com.radian1001.projects.Lovable_clone.dto.member.InviteMemberRequest;
import com.radian1001.projects.Lovable_clone.dto.member.MemberResponse;
import com.radian1001.projects.Lovable_clone.dto.member.UpdateMemberRequest;

import java.util.List;

/**
 * Service contract for project membership management.
 *
 * TODO:
 * Add an implementation that enforces invitation, role update, and removal permissions.
 */

public interface ProjectMemberService {
    /**
     * Returns the members of the given project visible to the acting user.
     */
    List<MemberResponse> getProjectMembers(Long projectId, Long userId);

    /**
     * Invites a new member into the given project.
     */
    MemberResponse inviteMember(Long projectId, InviteMemberRequest inviteMemberRequest, Long userId);

    /**
     * Updates the role or membership state for an existing project member.
     */
    MemberResponse updateMemberRequest(Long memberId, Long projectId, UpdateMemberRequest updateMemberRequest, Long userId);

     /**
      * Removes a member from the given project.
      */
     MemberResponse deleteProjectMember(Long projectId, Long memberId, Long userId);
}
