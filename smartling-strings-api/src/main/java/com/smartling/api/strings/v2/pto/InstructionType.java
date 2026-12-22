package com.smartling.api.strings.v2.pto;

/**
 * Known values of {@link InstructionPTO#getType()}.
 * <p>
 * The type is returned as a plain string, so a value added on the server later
 * does not break deserialization; compare against these constants instead.
 * </p>
 */
public interface InstructionType
{
    /** Manually added to the string. */
    String STRING_INSTRUCTION = "STRING_INSTRUCTION";
    /** Inherited from a source file directive. */
    String DOCUMENT_INSTRUCTION = "DOCUMENT_INSTRUCTION";
}
