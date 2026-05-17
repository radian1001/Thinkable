package com.radian1001.projects.Lovable_clone.service;

import com.radian1001.projects.Lovable_clone.dto.project.ProjectRequest;
import com.radian1001.projects.Lovable_clone.dto.project.ProjectResponse;
import com.radian1001.projects.Lovable_clone.dto.project.ProjectSummaryRecord;
import org.jspecify.annotations.Nullable;

import java.util.List;

/**
 * Project service contract used by the controller layer.
 *
 * Why this class exists:
 * It keeps project business rules out of REST controllers.
 *
 * Where it is used:
 * Injected into {@code ProjectController} for project list, detail, and create flows.
 *
 * TODO:
 * Add an implementation backed by {@code ProjectRepository} with ownership and
 * membership validation.
 */
public interface ProjectService {
     /**
      * Returns the projects visible to the given user.
      *
      * Where it is used:
      * Called by {@code ProjectController.getAllProjects()}.
      */
     List<ProjectSummaryRecord> getAllProject(Long userId);

     /**
      * Returns a single project after validating user access.
      *
      * Where it is used:
      * Called by {@code ProjectController.getProjectById(...)}.
      */
     ProjectResponse getProjectById(Long id, Long userId);

     /**
      * Creates a new project for the given user.
      *
      * Where it is used:
      * Called by {@code ProjectController.createProject(...)}.
      */
     ProjectResponse createProject(Long userId, ProjectRequest request);

     ProjectResponse updateProject(Long id, ProjectRequest projectRequest, Long userId);

     void deleteProject(Long id, Long userId);
}
