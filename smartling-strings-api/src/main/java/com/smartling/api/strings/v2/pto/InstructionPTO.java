package com.smartling.api.strings.v2.pto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InstructionPTO
{
    /**
     * Unique identifier. {@code null} for instructions derived from file directives.
     */
    private String uid;
    /**
     * Instruction source type, for example {@code STRING_INSTRUCTION} (manually added to the string)
     * or {@code DOCUMENT_INSTRUCTION} (inherited from a source file directive).
     */
    private String type;
    private Date createdDate;
    private Date modifiedDate;
    /**
     * Instruction text (may contain Markdown or image links).
     */
    private String text;
    /**
     * Source file URI. Present only for the {@code DOCUMENT_INSTRUCTION} type.
     */
    private String contentFileUri;
    private String attachmentUrl;
    private String attachmentUri;
    private String attachmentContentType;
    private String userUid;
    /**
     * Whether the authenticated user can edit this instruction.
     */
    private boolean editable;
    private String label;
    private boolean enabled;
    private String modifiedByUserUid;
}
