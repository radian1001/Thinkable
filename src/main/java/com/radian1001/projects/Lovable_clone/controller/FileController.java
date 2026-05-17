package com.radian1001.projects.Lovable_clone.controller;

import com.radian1001.projects.Lovable_clone.dto.files.FileContentResponse;
import com.radian1001.projects.Lovable_clone.dto.files.FileNodes;
import com.radian1001.projects.Lovable_clone.service.FileService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller for project file browsing endpoints.
 *
 * TODO:
 * Replace hardcoded user ids with authenticated user context and validate file-path routing.
 */
@RestController
@RequestMapping("/api/projects/{projectId}/files")
public class FileController {

    // Service used to fetch the project file tree and file contents for the client.
    private final FileService fileService;

    public FileController(FileService fileService) {
        this.fileService = fileService;
    }

    /**
     * Returns the file tree for a project visible to the current user.
     */
    @GetMapping
    public ResponseEntity<List<FileNodes>> getFileTree(@PathVariable Long projectId){
        Long userId=1L;
        return ResponseEntity.ok(fileService.getFileTree(userId,projectId));
    }

    /**
     * Returns the content of one file inside the given project.
     */
    @GetMapping("/{*path}")
    public ResponseEntity<FileContentResponse> getFile(
            @PathVariable Long projectId,
            @PathVariable String path
    ){
        Long userId=1L;
        return ResponseEntity.ok(fileService.getFileContent(projectId,path,userId));
    }
}
