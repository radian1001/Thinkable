package com.radian1001.projects.Lovable_clone.service.impl;

import com.radian1001.projects.Lovable_clone.dto.member.InviteMemberRequest;
import com.radian1001.projects.Lovable_clone.dto.member.MemberResponse;
import com.radian1001.projects.Lovable_clone.dto.member.UpdateMemberRequest;
import com.radian1001.projects.Lovable_clone.entity.Project;
import com.radian1001.projects.Lovable_clone.entity.ProjectMember;
import com.radian1001.projects.Lovable_clone.entity.ProjectMemberId;
import com.radian1001.projects.Lovable_clone.entity.User;
import com.radian1001.projects.Lovable_clone.error.ResourceNotFoundException;
import com.radian1001.projects.Lovable_clone.mapper.ProjectMemberMapper;
import com.radian1001.projects.Lovable_clone.repositories.ProjectMemberRepository;
import com.radian1001.projects.Lovable_clone.repositories.ProjectRepository;
import com.radian1001.projects.Lovable_clone.repositories.UserRepository;
import com.radian1001.projects.Lovable_clone.service.ProjectMemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
// ...existing code...

@Service
@RequiredArgsConstructor
public class ProjectMemberServiceImpl implements ProjectMemberService {
    private final ProjectMemberRepository projectMemberRepository;
    private final ProjectRepository projectRepository;
    private final ProjectMemberMapper projectMemberMapper;
    private final UserRepository userRepository;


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
        //only project owner can invite new members to the project so we need to check if the userId is the owner of the projectId and then we can invite new member to the project and return the member response.
        Project project= getProjectIfUserHasAccess(projectId, userId);
        if(!project.getOwner().getId().equals(userId)){
            throw new RuntimeException("Only project owner can invite new members to the project");
        }

        User invitee= userRepository.findByEmail(inviteMemberRequest.email())
                .orElseThrow(() -> new RuntimeException("User with email " + inviteMemberRequest.email() + " not found"));

        if(!invitee.getId().equals(userId)){
            throw new RuntimeException("Project owner cannot invite themselves to the project");
        }
        ProjectMemberId projectMemberId= new ProjectMemberId(projectId, invitee.getId());

        if(projectMemberRepository.existsById(projectMemberId)){
            throw new RuntimeException("User with email " + inviteMemberRequest.email() + " is already a member of the project");
        }

        ProjectMember projectMember= ProjectMember.builder()
                .id(projectMemberId)
                .project(project)
                .user(invitee)
                .projectRole(inviteMemberRequest.projectRole()) // Default role for invited members
                .invitedAt(Instant.now())
                .build();

        projectMemberRepository.save(projectMember);

        return projectMemberMapper.toMemberResponseFromProjectMember(projectMember);
    }

    @Override
    public MemberResponse updateMemberRequest(Long memberId, Long projectId, UpdateMemberRequest updateMemberRequest, Long userId) {
        //only user who is the owner of the project can update the member role of the project so we need to check if the userId is the owner of the projectId and then we can update the member role of the project and return the member response.
        Project project = getProjectIfUserHasAccess(projectId, userId);
        if (!project.getOwner().getId().equals(userId)) {
            throw new RuntimeException("Only project owner can update member role of the project");
        }

        //now checking if the memberId is a member of the projectId and then we can update the member role of the project and return the member response.
        ProjectMemberId projectMemberId = new ProjectMemberId(projectId, memberId);
        ProjectMember projectMember = projectMemberRepository.findById(projectMemberId)
                .orElseThrow(() -> new RuntimeException("Member with id " + memberId + " is not a member of the project with id " + projectId));
        projectMember.setProjectRole(updateMemberRequest.role());
        projectMemberRepository.save(projectMember);
        return projectMemberMapper.toMemberResponseFromProjectMember(projectMember);

    }

    @Override
    public void deleteProjectMember(Long projectId, Long memberId, Long userId) {
        //checking if the userId is the owner of the projectId and then we can delete the member from the project and return the member response.
        Project project = getProjectIfUserHasAccess(projectId, userId);
        if (!project.getOwner().getId().equals(userId)) {
            throw new RuntimeException("Only project owner can delete member from the project");
        }
        ProjectMemberId projectMemberId = new ProjectMemberId(projectId, memberId);
        ProjectMember projectMember = projectMemberRepository.findById(projectMemberId)
                .orElseThrow(() -> new RuntimeException("Member with id " + memberId + " is not a member of the project with id " + projectId));
        projectMemberRepository.delete(projectMember);


    }

    public Project getProjectIfUserHasAccess(Long projectId, Long userId) {
        return projectRepository.findByIdAndOwnerIdAndDeletedAtIsNull(projectId, userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Project not found for id: " + projectId, // exception message
                        "Project",
                        projectId.toString()
                ));
    }
}
