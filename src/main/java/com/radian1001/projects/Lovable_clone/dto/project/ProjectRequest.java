package com.radian1001.projects.Lovable_clone.dto.project;

import jakarta.validation.constraints.NotBlank;

/**
 * Request payload used to create or update a project.
 *
 * @param name user-facing project name shown in the dashboard and workspace
 *
 * TODO:
 * Extend this payload if project visibility or description becomes editable from the client.
 */
public record ProjectRequest(
        @NotBlank String name
) { }
