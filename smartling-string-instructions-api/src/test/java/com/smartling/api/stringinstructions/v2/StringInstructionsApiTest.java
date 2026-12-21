package com.smartling.api.stringinstructions.v2;

import com.smartling.api.stringinstructions.v2.pto.BulkCreateInstructionsCommandPTO;
import com.smartling.api.v2.client.ClientConfiguration;
import com.smartling.api.v2.client.DefaultClientConfiguration;
import com.smartling.api.v2.client.auth.BearerAuthStaticTokenFilter;
import com.smartling.api.v2.client.exception.client.ValidationErrorException;
import com.smartling.api.v2.response.EmptyData;
import com.smartling.api.v2.response.ResponseCode;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import okhttp3.mockwebserver.RecordedRequest;
import org.apache.http.HttpStatus;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import javax.ws.rs.core.HttpHeaders;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertThrows;

public class StringInstructionsApiTest
{
    private static final String PROJECT_UID = "a1b2c3d4e";
    private static final String HASHCODE_1 = "1756c52b143867ba428c03fbcfca9697";
    private static final String HASHCODE_2 = "2867d63c254978cb539d14fcdb5a7708";
    private static final String INSTRUCTION_TEXT = "Keep the product name in English.";

    private static final String EMPTY_SUCCESS_RESPONSE = "{\"response\":{\"code\":\"SUCCESS\",\"data\":null}}";
    private static final String VALIDATION_ERROR_RESPONSE =
        "{\"response\":{\"code\":\"VALIDATION_ERROR\",\"errors\":[{"
            + "\"key\":\"api.request.validation.string.instructions.no.hashcodes.provided\","
            + "\"message\":\"At least one string hashcode must be specified\""
            + "}]}}";

    private MockWebServer mockWebServer;
    private StringInstructionsApi stringInstructionsApi;

    @Before
    public void setUp() throws Exception
    {
        mockWebServer = new MockWebServer();
        mockWebServer.start();

        final StringInstructionsApiFactory factory = new StringInstructionsApiFactory();
        final BearerAuthStaticTokenFilter tokenFilter = new BearerAuthStaticTokenFilter("foo");
        final ClientConfiguration config = DefaultClientConfiguration.builder().baseUrl(mockWebServer.url("/").url()).build();

        stringInstructionsApi = factory.buildApi(tokenFilter, config);
    }

    @After
    public void tearDown() throws Exception
    {
        mockWebServer.shutdown();
    }

    @Test
    public void testGetApiClass()
    {
        assertEquals(StringInstructionsApi.class, new StringInstructionsApiFactory().getApiClass());
    }

    @Test
    public void testBulkCreateInstructions() throws Exception
    {
        assignResponse(HttpStatus.SC_OK, EMPTY_SUCCESS_RESPONSE);
        final BulkCreateInstructionsCommandPTO command =
            new BulkCreateInstructionsCommandPTO(Arrays.asList(HASHCODE_1, HASHCODE_2), INSTRUCTION_TEXT);

        final EmptyData result = stringInstructionsApi.bulkCreateInstructions(PROJECT_UID, command);

        final RecordedRequest request = mockWebServer.takeRequest();
        assertNotNull(result);
        assertEquals("POST", request.getMethod());
        assertEquals("/string-instructions-api/v2/projects/" + PROJECT_UID + "/strings/bulk-instructions", request.getPath());
        assertEquals(
            "{\"stringHashcodes\":[\"" + HASHCODE_1 + "\",\"" + HASHCODE_2 + "\"],\"instructionText\":\"" + INSTRUCTION_TEXT + "\"}",
            request.getBody().readUtf8()
        );
    }

    @Test
    public void testBulkCreateInstructionsValidationError()
    {
        assignResponse(HttpStatus.SC_BAD_REQUEST, VALIDATION_ERROR_RESPONSE);
        final BulkCreateInstructionsCommandPTO command =
            new BulkCreateInstructionsCommandPTO(Collections.emptyList(), INSTRUCTION_TEXT);

        final ValidationErrorException exception = assertThrows(
            ValidationErrorException.class,
            () -> stringInstructionsApi.bulkCreateInstructions(PROJECT_UID, command)
        );

        assertEquals(ResponseCode.VALIDATION_ERROR, exception.getResponseCode());
        assertEquals(1, exception.getErrors().size());
        assertEquals("api.request.validation.string.instructions.no.hashcodes.provided", exception.getErrors().get(0).getKey());
    }

    private void assignResponse(final int httpStatusCode, final String body)
    {
        final MockResponse response = new MockResponse()
            .setResponseCode(httpStatusCode)
            .setHeader(HttpHeaders.CONTENT_LENGTH, body.length())
            .setHeader(HttpHeaders.CONTENT_TYPE, "application/json; charset=utf-8")
            .setBody(body);

        mockWebServer.enqueue(response);
    }
}
