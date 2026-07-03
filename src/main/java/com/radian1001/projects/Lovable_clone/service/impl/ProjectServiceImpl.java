package com.radian1001.projects.Lovable_clone.service.impl;

import com.radian1001.projects.Lovable_clone.dto.auth.ProfileResponse;
import com.radian1001.projects.Lovable_clone.dto.project.ProjectRequest;
import com.radian1001.projects.Lovable_clone.dto.project.ProjectResponse;
import com.radian1001.projects.Lovable_clone.dto.project.ProjectSummaryRecord;
import com.radian1001.projects.Lovable_clone.entity.Project;
import com.radian1001.projects.Lovable_clone.entity.ProjectMember;
import com.radian1001.projects.Lovable_clone.entity.ProjectMemberId;
import com.radian1001.projects.Lovable_clone.entity.User;
import com.radian1001.projects.Lovable_clone.enums.ProjectRole;
import com.radian1001.projects.Lovable_clone.error.ResourceNotFoundException;
import com.radian1001.projects.Lovable_clone.mapper.ProjectMapper;
import com.radian1001.projects.Lovable_clone.repositories.ProjectRepository;
import com.radian1001.projects.Lovable_clone.repositories.UserRepository;
import com.radian1001.projects.Lovable_clone.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final ProjectMapper projectMapper;
    private final com.radian1001.projects.Lovable_clone.repositories.ProjectMemberRepository projectMemberRepository;

    @Override
    public List<ProjectSummaryRecord> getAllProject(Long userId) {
//        User user= userRepository.findById(userId).orElseThrow();
        List<Project>project=projectRepository.findByAccessibleByUserId(userId);
        return projectMapper.toListProjectSummaryRecord(project);
    }

    @Override
    public ProjectResponse getProjectById(Long id, Long userId) {
        Project project=getProjectIfUserHasAccess(id,userId);
        return projectMapper.toProjectResponse(project);

    }

    @Override
    public ProjectResponse createProject(Long userId, ProjectRequest request) {

       // we will be using spring security for this as well
        User user= userRepository.findById(userId).orElseThrow(()->new ResourceNotFoundException(
                "User not found for id: " + userId, // exception message
                "User",
                userId.toString()
        ));
        Project project=Project.builder()
                .name(request.name())
                .isPublic(false)
                .build();
        project=projectRepository.save(project);

        //for the owner we will be creating the projectMemberRecord
        ProjectMemberId projectMemberId= new ProjectMemberId(project.getId(),userId);
        ProjectMember projectMember= ProjectMember.builder()
                .id(projectMemberId)
                .project(project)
                .user(user)
                .projectRole(ProjectRole.OWNER)
                .invitedAt(Instant.now())
                .acceptedAt(Instant.now())
                .build();

        projectMemberRepository.save(projectMember);

//        // Approach 2: Automatically add the owner to the ProjectMember table!
//        com.radian1001.projects.Lovable_clone.entity.ProjectMember ownerMembership = com.radian1001.projects.Lovable_clone.entity.ProjectMember.builder()
//                .id(new com.radian1001.projects.Lovable_clone.entity.ProjectMemberId(project.getId(), user.getId()))
//                .project(project)
//                .user(user)
//                .projectRole(com.radian1001.projects.Lovable_clone.enums.ProjectRole.EDITOR) // Assuming EDITOR is the highest role for now
//                .invitedAt(null) // Not invited, they created it!
//                .acceptedAt(Instant.now()) // Immediately active
//                .build();
//        projectMemberRepository.save(ownerMembership);

        return projectMapper.toProjectResponse(project);
    }

    @Override
    public ProjectResponse updateProject(Long id, ProjectRequest projectRequest, Long userId) {
        Project project=getProjectIfUserHasAccess(id,userId);
        if(projectRequest.name()!=null){
            project.setName(projectRequest.name());
        }
        return projectMapper.toProjectResponse(project);
    }

    @Override
    public void deleteProject(Long id, Long userId) {
        Project project=getProjectIfUserHasAccess(id,userId);
        project.setDeletedAt(Instant.now());
        projectRepository.save(project);
    }

    private ProfileResponse ownerProfile(Long userId) {
        return null;
    }

    public Project getProjectIfUserHasAccess(Long projectId, Long userId) {
        return projectRepository.findByIdAndDeletedAtIsNull(projectId, userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Project not found for id: " + projectId, // exception message
                        "Project",
                        projectId.toString()
                ));
    }
}
