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
     * Instruction source type. Known values are declared in {@link InstructionType}.
     */
    private String type;
    private Date createdDate;
    private Date modifiedDate;
    /**
     * Instruction text (may contain Markdown or image links).
     */
    private String text;
    /**
     * Source file URI. Present only for {@link InstructionType#DOCUMENT_INSTRUCTION}.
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
