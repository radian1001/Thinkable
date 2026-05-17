package com.radian1001.projects.Lovable_clone.service.impl;

import com.radian1001.projects.Lovable_clone.dto.member.InviteMemberRequest;
import com.radian1001.projects.Lovable_clone.dto.member.MemberResponse;
import com.radian1001.projects.Lovable_clone.dto.member.UpdateMemberRequest;
import com.radian1001.projects.Lovable_clone.enums.ProjectRole;
import com.radian1001.projects.Lovable_clone.service.ProjectMemberService;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class ProjectMemberServiceImpl implements ProjectMemberService {

    @Override
    public List<MemberResponse> getProjectMembers(Long projectId, Long userId) {
        Instant now = Instant.now();
        return List.of(
                buildMember(userId, "Owner " + userId, "owner" + userId + "@example.com", ProjectRole.EDITOR, now.minusSeconds(86400)),
                buildMember(userId + 1, "Viewer " + (userId + 1), "viewer" + (userId + 1) + "@example.com", ProjectRole.VIEWER, now.minusSeconds(43200))
        );
    }

    @Override
    public MemberResponse inviteMember(Long projectId, InviteMemberRequest inviteMemberRequest, Long userId) {
        Long memberId = Math.max(2L, Instant.now().getEpochSecond());
        String name = inviteMemberRequest.email().split("@")[0];
        return buildMember(memberId, name, inviteMemberRequest.email(), inviteMemberRequest.projectRole(), Instant.now());
    }

    @Override
    public MemberResponse updateMemberRequest(Long memberId, Long projectId, UpdateMemberRequest updateMemberRequest, Long userId) {
        return buildMember(
                memberId,
                "Member " + memberId,
                "member" + memberId + "@example.com",
                updateMemberRequest.role(),
                Instant.now().minusSeconds(7200)
        );
    }

    @Override
    public MemberResponse deleteProjectMember(Long projectId, Long memberId, Long userId) {
        return buildMember(
                memberId,
                "Member " + memberId,
                "member" + memberId + "@example.com",
                ProjectRole.VIEWER,
                Instant.now().minusSeconds(7200)
        );
    }

    private MemberResponse buildMember(
            Long id,
            String name,
            String email,
            ProjectRole projectRole,
            Instant invitedAt
    ) {
        return new MemberResponse(
                id,
                name,
                "https://api.dicebear.com/7.x/initials/svg?seed=" + name.replace(" ", ""),
                email,
                projectRole,
                invitedAt
        );
    }
}
