package com.radian1001.projects.Lovable_clone.dto.files;

import java.time.Instant;

/**
 * One node inside the project file tree.
 *
 * @param path file or directory path used by the UI tree component
 * @param modifiedAt timestamp used to show when the node was last changed
 * @param size file size used for display or sorting
 * @param type node type such as file or folder used for UI rendering
 *
 * TODO:
 * Rename this record to {@code FileNode} if a singular name is preferred.
 */
public record FileNodes(
        String path,
        Instant modifiedAt,
        Long size,
        String type
) {
}
