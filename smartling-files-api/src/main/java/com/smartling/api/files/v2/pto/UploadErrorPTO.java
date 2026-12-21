package com.smartling.api.files.v2.pto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * Reason of a {@link UploadStatus#FAILED} upload.
 * Known keys: {@code parse.error}, {@code file.no.strings}, {@code file.processing.failed}.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UploadErrorPTO
{
    private String key;
    private String message;
    private Map<String, Object> details;
}
