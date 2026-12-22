package com.smartling.api.stringinstructions.v2;

import com.smartling.api.stringinstructions.v2.pto.BulkCreateInstructionsCommandPTO;
import com.smartling.api.v2.response.EmptyData;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Path("/string-instructions-api/v2")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public interface StringInstructionsApi extends AutoCloseable
{
    /**
     * Adds the same instruction to multiple strings.
     *
     * <p>
     *     Creates a new enabled string instruction with the given text for every listed string
     *     in the project. All instructions are saved in a single transaction.
     * </p>
     * <p>
     *     Limits: at most 1000 hashcodes per request; instruction text is at most 5000 characters.
     * </p>
     * <p>
     *     Each call adds a new instruction: existing instructions on the same strings are neither
     *     replaced nor deduplicated, so repeating a request creates duplicate active instructions.
     *     Hashcodes that do not match a string in the project are silently skipped.
     * </p>
     *
     * @param projectUid the project identifier
     * @param command    the string hashcodes and the instruction text to add to them
     * @return empty data on success
     */
    @POST
    @Path("/projects/{projectUid}/strings/bulk-instructions")
    EmptyData bulkCreateInstructions(@PathParam("projectUid") String projectUid, BulkCreateInstructionsCommandPTO command);
}
