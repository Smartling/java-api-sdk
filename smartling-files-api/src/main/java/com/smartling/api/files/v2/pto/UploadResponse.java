package com.smartling.api.files.v2.pto;

import com.smartling.api.v2.response.Error;
import com.smartling.api.v2.response.ResponseData;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * State of an asynchronous file upload. Fields that do not apply to the current status are {@code null}.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UploadResponse implements ResponseData
{
    private String uploadUid;
    /**
     * {@code null} in the answer of {@link com.smartling.api.files.v2.FilesApi#createUpload}.
     */
    private UploadStatus status;
    private Date createdDate;
    /**
     * Present when the upload has {@link UploadStatus#SUCCEEDED} or {@link UploadStatus#FAILED}.
     */
    private Date processedDate;
    /**
     * Whether the previous version of the file is still in place after a {@link UploadStatus#FAILED} upload; {@code null} if unknown.
     */
    private Boolean previousVersionKept;
    /**
     * Present when the upload has {@link UploadStatus#FAILED}.
     * Known keys: {@code parse.error}, {@code file.no.strings}, {@code file.processing.failed}.
     */
    private Error error;
    private UploadFileInfoPTO file;
}
