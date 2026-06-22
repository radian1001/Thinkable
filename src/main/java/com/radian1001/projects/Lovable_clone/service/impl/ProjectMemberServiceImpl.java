package com.radian1001.projects.Lovable_clone.service.impl;

import com.radian1001.projects.Lovable_clone.dto.member.InviteMemberRequest;
import com.radian1001.projects.Lovable_clone.dto.member.MemberResponse;
import com.radian1001.projects.Lovable_clone.dto.member.UpdateMemberRequest;
import com.radian1001.projects.Lovable_clone.entity.Project;
import com.radian1001.projects.Lovable_clone.enums.ProjectRole;
import com.radian1001.projects.Lovable_clone.mapper.ProjectMemberMapper;
import com.radian1001.projects.Lovable_clone.repositories.ProjectMemberRepository;
import com.radian1001.projects.Lovable_clone.repositories.ProjectRepository;
import com.radian1001.projects.Lovable_clone.service.ProjectMemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProjectMemberServiceImpl implements ProjectMemberService {
    private final ProjectMemberRepository projectMemberRepository;
    private final ProjectRepository projectRepository;
    private final ProjectMemberMapper projectMemberMapper;


    //from this method we need to all the project member in the projectId and here userId is the user who is requesting the members of the project. We need to check if the userId has access to the projectId and then return the list of members of that project.
    @Override
    public List<MemberResponse> getProjectMembers(Long projectId, Long userId) {
        // 1. Validate user access and fetch the project
        Project project = getProjectIfUserHasAccess(projectId, userId);

        List<MemberResponse> allMembers = new ArrayList<>();

        // 2. The project owner is implicitly a member, so add them first
        allMembers.add(projectMemberMapper.toProjectMemberResponseFromOwner(project.getOwner()));

        // 3. Fetch the rest of the members from DB, map them, and add directly to our list
        projectMemberRepository.findByIdProjectId(projectId).stream()
                .map(projectMemberMapper::toMemberResponseFromProjectMember)
                .forEach(allMembers::add); // This avoids creating a temporary list in memory!

        return allMembers;
    }

    @Override
    public MemberResponse inviteMember(Long projectId, InviteMemberRequest inviteMemberRequest, Long userId) {
     return null;
    }

    @Override
    public MemberResponse updateMemberRequest(Long memberId, Long projectId, UpdateMemberRequest updateMemberRequest, Long userId) {
        return null;
    }

    @Override
    public MemberResponse deleteProjectMember(Long projectId, Long memberId, Long userId) {
        return null;
    }

    public Project getProjectIfUserHasAccess(Long projectId, Long userId) {
        return projectRepository.findByIdAndOwnerIdAndDeletedAtIsNull(projectId, userId)
                .orElseThrow(() -> new RuntimeException("User does not have access to this project"));
    }
}
