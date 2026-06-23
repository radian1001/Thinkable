package com.radian1001.projects.Lovable_clone.controller;

import com.radian1001.projects.Lovable_clone.dto.project.ProjectRequest;
import com.radian1001.projects.Lovable_clone.dto.project.ProjectResponse;
import com.radian1001.projects.Lovable_clone.dto.project.ProjectSummaryRecord;
import com.radian1001.projects.Lovable_clone.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for project-related endpoints.
 *
 * Why this class exists:
 * It exposes project list, project detail, and project creation APIs while
 * delegating the business logic to {@code ProjectService}.
 *
 * Where it is used:
 * Called by frontend or API clients through the {@code /api/projects} routes.
 *
 * TODO:
 * Replace hardcoded user ids with the authenticated principal and remove
 * placeholder code once update endpoints are implemented.
 */
@RestController
@RequestMapping("/api/projects")
public class ProjectController {
    // Service used to read, create, update, and delete project data.
    private final ProjectService projectService;

    @Autowired
    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    /**
     * Returns all projects available to the current user.
     *
     * Why this method exists:
     * The dashboard needs a list endpoint to render the user's projects.
     *
     * Where it is used:
     * Intended for {@code GET /api/projects}.
     *
     * TODO:
     * Use the authenticated user id instead of the current placeholder value.
     */
    @GetMapping
    public ResponseEntity<List<ProjectSummaryRecord>> getAllProjects(){
        Long userId=1L;
        return ResponseEntity.ok(projectService.getAllProject(userId));

    }

    /**
     * Returns one project by id after access validation.
     *
     * Why this method exists:
     * The workspace/details screen needs a way to fetch one specific project.
     *
     * Where it is used:
     * Intended for {@code GET /api/projects/{id}}.
     *
     * TODO:
     * Enforce membership or ownership checks in the service implementation.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponse> getProjectById(@PathVariable Long id){
        Long userId=1L;
        return ResponseEntity.ok(projectService.getProjectById(id,userId));
    }

    /**
     * Creates a new project for the current user.
     *
     * Why this method exists:
     * The client needs a create endpoint to persist new projects from the UI.
     *
     * Where it is used:
     * Intended for {@code POST /api/projects}.
     *
     * TODO:
     * Add request validation and replace the placeholder user id with the authenticated one.
     */
    @PostMapping
    public ResponseEntity<ProjectResponse>createProject(@RequestBody @Valid ProjectRequest request){
        Long userId=1L;
        return ResponseEntity.status(HttpStatus.CREATED).body(projectService.createProject(userId,request));
    }

    /**
     * Updates one existing project.
     *
     * TODO:
     * Replace the placeholder user id with the authenticated one and validate edit permissions.
     */
    @PatchMapping("/{id}")
    public ResponseEntity<ProjectResponse> updateProject(@RequestBody @Valid ProjectRequest projectRequest,@PathVariable Long id) {
        Long userId = 1L;
        return ResponseEntity.ok(projectService.updateProject(id,projectRequest,userId));
    }

    /**
     * Deletes one existing project.
     *
     * TODO:
     * Replace the placeholder user id with the authenticated one and validate delete permissions.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id){
        Long userId=1L;
        projectService.deleteProject(id,userId);
        return ResponseEntity.noContent().build();

    }

}
