package com.radian1001.projects.Lovable_clone.service.impl;

import com.radian1001.projects.Lovable_clone.dto.files.FileContentResponse;
import com.radian1001.projects.Lovable_clone.dto.files.FileNodes;
import com.radian1001.projects.Lovable_clone.service.FileService;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class FileServiceImpl implements FileService {

    @Override
    public List<FileNodes> getFileTree(Long userId, Long projectId) {
        Instant now = Instant.now();
        return List.of(
                new FileNodes("src", now.minusSeconds(7200), 0L, "folder"),
                new FileNodes("src/main.jsx", now.minusSeconds(3600), 1024L, "file"),
                new FileNodes("src/App.jsx", now.minusSeconds(1800), 2048L, "file"),
                new FileNodes("package.json", now.minusSeconds(900), 512L, "file")
        );
    }

    @Override
    public FileContentResponse getFileContent(Long projectId, String path, Long userId) {
        String normalizedPath = path == null || path.isBlank() ? "README.md" : path;
        String content = """
                // Placeholder file content
                // Project id: %d
                // User id: %d

                Opened path: %s
                """.formatted(projectId, userId, normalizedPath);
        return new FileContentResponse(normalizedPath, content);
    }
}
