package com.smartling.api.files.v2.pto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * File of an asynchronous upload.
 * For a PDF upload it is the converted {@code .docx} file: {@code fileUri} ends with {@code .docx}, {@code fileType} is {@code docx}.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UploadFileInfoPTO
{
    private String fileUri;
    /**
     * Absent until known; always present once the upload has {@link UploadStatus#SUCCEEDED}.
     */
    private String fileUid;
    /**
     * Lowercase file type, e.g. {@code json}, {@code docx}.
     */
    private String fileType;
    /**
     * Directives applied to the file; present only once the upload has {@link UploadStatus#SUCCEEDED}.
     */
    private Map<String, Object> directives;
}
