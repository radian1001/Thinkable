package com.radian1001.projects.Lovable_clone.service.impl;

import com.radian1001.projects.Lovable_clone.dto.auth.ProfileResponse;
import com.radian1001.projects.Lovable_clone.dto.project.ProjectRequest;
import com.radian1001.projects.Lovable_clone.dto.project.ProjectResponse;
import com.radian1001.projects.Lovable_clone.dto.project.ProjectSummaryRecord;
import com.radian1001.projects.Lovable_clone.entity.Project;
import com.radian1001.projects.Lovable_clone.entity.User;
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

    @Override
    public List<ProjectSummaryRecord> getAllProject(Long userId) {
//        User user= userRepository.findById(userId).orElseThrow();
        List<Project>project=projectRepository.findByAccessibleByUserId(userId);
        return projectMapper.toListProjectSummaryRecord(project);
    }

    @Override
    public ProjectResponse getProjectById(Long id, Long userId) {
        Project project=projectRepository.findByIdAndOwnerIdAndDeletedAtIsNull(id,userId).orElseThrow();
        return projectMapper.toProjectResponse(project);

    }

    @Override
    public ProjectResponse createProject(Long userId, ProjectRequest request) {
        User user= userRepository.findById(userId).orElseThrow();
        Project project=Project.builder()
                .name(request.name())
                .owner(user)
                .build();
        project=projectRepository.save(project);
        return projectMapper.toProjectResponse(project);
    }

    @Override
    public ProjectResponse updateProject(Long id, ProjectRequest projectRequest, Long userId) {
        Project project=projectRepository.findByIdAndOwnerIdAndDeletedAtIsNull(id,userId).orElseThrow();
        if(projectRequest.name()!=null){
            project.setName(projectRequest.name());
        }
        return projectMapper.toProjectResponse(project);
    }

    @Override
    public void deleteProject(Long id, Long userId) {
        Project project=projectRepository.findByIdAndOwnerIdAndDeletedAtIsNull(id,userId).orElseThrow();
        project.setDeletedAt(Instant.now());
        projectRepository.save(project);
    }

    private ProfileResponse ownerProfile(Long userId) {
        return null;
    }
}
