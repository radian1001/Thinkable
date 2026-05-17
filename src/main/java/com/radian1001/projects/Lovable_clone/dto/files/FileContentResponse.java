package com.radian1001.projects.Lovable_clone.dto.files;

/**
 * Response payload containing the content of one project file.
 *
 * @param path file path used by the client to identify which file is opened
 * @param content textual content of the requested file
 *
 * TODO:
 * Add encoding or binary-file handling metadata if non-text files are supported.
 */
public record FileContentResponse(
        String path,
        String content
) {
}
