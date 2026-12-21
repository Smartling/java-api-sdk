package com.smartling.api.strings.v2.pto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StringInstructionsCommandPTO
{
    /**
     * Hashcodes of strings to retrieve instructions for. Maximum 1000.
     */
    private List<String> hashcodes;

    /**
     * When true, deduplicate instructions that appear across multiple strings.
     */
    private Boolean excludeDuplicatedStringInstructions;
}
