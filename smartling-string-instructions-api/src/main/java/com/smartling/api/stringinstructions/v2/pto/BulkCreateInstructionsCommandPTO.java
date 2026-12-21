package com.smartling.api.stringinstructions.v2.pto;

import java.util.List;

public class BulkCreateInstructionsCommandPTO
{
    private List<String> stringHashcodes;
    private String instructionText;

    public BulkCreateInstructionsCommandPTO()
    {
    }

    public BulkCreateInstructionsCommandPTO(List<String> stringHashcodes, String instructionText)
    {
        this.stringHashcodes = stringHashcodes;
        this.instructionText = instructionText;
    }

    public List<String> getStringHashcodes()
    {
        return stringHashcodes;
    }

    public BulkCreateInstructionsCommandPTO setStringHashcodes(List<String> stringHashcodes)
    {
        this.stringHashcodes = stringHashcodes;
        return this;
    }

    public String getInstructionText()
    {
        return instructionText;
    }

    public BulkCreateInstructionsCommandPTO setInstructionText(String instructionText)
    {
        this.instructionText = instructionText;
        return this;
    }
}
