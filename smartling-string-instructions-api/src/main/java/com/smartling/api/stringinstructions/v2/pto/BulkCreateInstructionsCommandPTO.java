package com.smartling.api.stringinstructions.v2.pto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BulkCreateInstructionsCommandPTO
{
    /**
     * Hashcodes of the source strings to add the instruction to. At least 1, at most 1000.
     */
    private List<String> stringHashcodes;

    /**
     * Instruction text. Must not be blank; at most 5000 characters.
     */
    private String instructionText;
}
