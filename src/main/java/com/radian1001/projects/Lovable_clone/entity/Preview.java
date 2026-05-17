package com.radian1001.projects.Lovable_clone.entity;

import com.radian1001.projects.Lovable_clone.enums.PreviewStatus;
import jakarta.persistence.Entity;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

/**
 * Represents one running or historical preview environment for a project.
 *
 * TODO:
 * Add infrastructure identifiers and persistence rules once preview orchestration is connected.
 */
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@Data

@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Preview {

    // Unique identifier for preview instance
    // Acts as Primary Key
    // Each preview session (deployment/run) has its own ID
    Long id;

    // Reference to the project this preview belongs to
    // Many previews -> One project
    // Used to fetch all previews of a project
    Project project;

    // Namespace in container orchestration (e.g., Kubernetes)
    // Helps isolate resources (pods, services)
    // Example: "project-123-dev"
    String namespace;

    // Name of the pod/container running this preview
    // Used to identify and manage runtime instance
    // Example: "preview-pod-xyz"
    String podName;

    // Public URL to access the running preview
    // Example: https://preview.myapp.com/xyz
    // Used by users to view live preview
    String previewUrl;

    // When the preview actually started running
    // Helps measure startup time / uptime
    Instant startedAt;

    // When the preview was terminated/stopped
    // If null -> still running
    // Helps track lifecycle of preview
    Instant terminatedAt;

    // When this preview record was created in DB
    // Useful for audit/logging
    Instant createdAt;

    // Current status of preview
    // Example: STARTING, RUNNING, FAILED, STOPPED
    // Helps in UI + system decisions
    PreviewStatus status;
}
