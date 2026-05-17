package com.radian1001.projects.Lovable_clone.service;

import com.radian1001.projects.Lovable_clone.dto.files.FileContentResponse;
import com.radian1001.projects.Lovable_clone.dto.files.FileNodes;


import java.util.List;

/**
 * Service contract for project file browsing use cases.
 *
 * TODO:
 * Add an implementation that validates project access and resolves files from the
 * chosen storage backend.
 */
public interface FileService {
    /**
     * Returns the file tree visible to the supplied user for the given project.
     */
    List<FileNodes> getFileTree(Long userId, Long projectId);

    /**
     * Returns the content of one file inside the project after access validation.
     */
    FileContentResponse getFileContent(Long projectId, String path, Long userId);
}
