package com.smartling.api.strings.v2;

import com.smartling.api.strings.v2.pto.AsyncStatusResponsePTO;
import com.smartling.api.strings.v2.pto.CreatedStringsListPTO;
import com.smartling.api.strings.v2.pto.GetSourceStringsCommandPTO;
import com.smartling.api.strings.v2.pto.InstructionPTO;
import com.smartling.api.strings.v2.pto.InstructionType;
import com.smartling.api.strings.v2.pto.SourceStringListPTO;
import com.smartling.api.strings.v2.pto.StringInstructionsCommandPTO;
import com.smartling.api.strings.v2.pto.StringInstructionsPTO;
import com.smartling.api.strings.v2.pto.StringsCreationPTO;
import com.smartling.api.strings.v2.pto.TranslationsCommandPTO;
import com.smartling.api.strings.v2.pto.TranslationsPTO;
import com.smartling.api.v2.client.ClientConfiguration;
import com.smartling.api.v2.client.DefaultClientConfiguration;
import com.smartling.api.v2.client.auth.BearerAuthStaticTokenFilter;
import com.smartling.api.v2.response.ListResponse;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import okhttp3.mockwebserver.RecordedRequest;
import org.apache.http.HttpStatus;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import javax.ws.rs.core.HttpHeaders;
import java.time.Instant;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

public class StringsApiTest
{
    private static final String PROJECT_UID = "project_uid";
    private static final String CREATE_STRINGS =
        "{"
        + "  \"response\": {"
        + "    \"code\": \"SUCCESS\","
        + "    \"data\": {"
        + "      \"items\": ["
        + "        {"
        + "          \"hashcode\": \"bd603147d945h3ec74d6874422ebe4e0\","
        + "          \"overWritten\": \"true\","
        + "          \"parsedStringText\": \"Search results for {0}:\","
        + "          \"stringText\": \"Search results for [city]:\","
        + "          \"variant\": \"variant value\""
        + "        }"
        + "      ],"
        + "      \"processUid\": \"d6414f8c-4gdf-4415-9a69-f8e7902ca9ec\","
        + "      \"stringCount\": 1,"
        + "      \"wordCount\": 4"
        + "    }"
        + "  }"
        + "}";

    private static final String ASYNC_PROCESSES =
        "{"
        + "  \"response\": {"
        + "    \"code\": \"SUCCESS\","
        + "    \"data\": {"
        + "      \"createdDate\": \"string\","
        + "      \"modifiedDate\": \"string\","
        + "      \"processState\": \"OPEN\","
        + "      \"processStatistics\": {"
        + "        \"errored\": 1,"
        + "        \"processed\": 2,"
        + "        \"requested\": 3,"
        + "        \"skipped\": 4"
        + "      },"
        + "      \"processUid\": \"string\""
        + "    }"
        + "  }"
        + "}";

    private static final String SOURCE_STRINGS =
        "{"
        + "  \"response\": {"
        + "    \"code\": \"SUCCESS\","
        + "    \"data\": {"
        + "      \"items\": ["
        + "        {"
        + "          \"hashcode\": \"string\","
        + "          \"keys\": ["
        + "            {"
        + "              \"fileUri\": \"string\","
        + "              \"key\": \"string\""
        + "            }"
        + "          ],"
        + "          \"parsedStringText\": \"string\","
        + "          \"stringText\": \"string\","
        + "          \"stringVariant\": \"string\""
        + "        }"
        + "      ],"
        + "      \"totalCount\": 0"
        + "    }"
        + "  }"
        +  "}";

    private static final String TRANSLATIONS =
        "{"
        + "  \"response\": {"
        + "    \"code\": \"SUCCESS\","
        + "    \"data\": {"
        + "      \"items\": ["
        + "        {"
        + "          \"hashcode\": \"string\","
        + "          \"keys\": ["
        + "            {"
        + "              \"fileUri\": \"string\","
        + "              \"key\": \"string\""
        + "            }"
        + "          ],"
        + "          \"parsedStringText\": \"string\","
        + "          \"stringText\": \"string\","
        + "          \"targetlocaleId\": \"string\","
        + "          \"translations\": ["
        + "            {"
        + "              \"modifiedDate\": \"string\","
        + "              \"pluralForm\": \"string\","
        + "              \"translation\": \"string\""
        + "            }"
        + "          ],"
        + "          \"variant\": \"string\","
        + "          \"workflowStepUid\": \"142473a4-f835-4548-8cd3-dff5018abdcb\""
        + "        }"
        + "      ],"
        + "      \"totalCount\": 0"
        + "    }"
        + "  }"
        + "}";

    private static final String INSTRUCTIONS_HASHCODE = "c603a7336704eddcd5bba0bc955245da";
    private static final String STRING_INSTRUCTIONS =
        "{"
        + "  \"response\": {"
        + "    \"code\": \"SUCCESS\","
        + "    \"data\": {"
        + "      \"totalCount\": 1,"
        + "      \"items\": ["
        + "        {"
        + "          \"hashcode\": \"" + INSTRUCTIONS_HASHCODE + "\","
        + "          \"instructions\": ["
        + "            {"
        + "              \"uid\": null,"
        + "              \"type\": \"DOCUMENT_INSTRUCTION\","
        + "              \"createdDate\": \"2022-06-10T11:50:29Z\","
        + "              \"text\": \"Instruction from source file\","
        + "              \"contentFileUri\": \"original.yaml\","
        + "              \"attachmentUrl\": \"/api/translations/instructions/file?fileUri=original.yaml\","
        + "              \"attachmentUri\": \"2.txt\","
        + "              \"attachmentContentType\": \"text/plain\","
        + "              \"userUid\": \"1776b16b6542\","
        + "              \"editable\": false,"
        + "              \"label\": \"Document instruction\","
        + "              \"enabled\": true"
        + "            },"
        + "            {"
        + "              \"uid\": \"398435541\","
        + "              \"type\": \"STRING_INSTRUCTION\","
        + "              \"createdDate\": \"2022-06-11T08:00:00Z\","
        + "              \"modifiedDate\": \"2022-06-12T09:30:00Z\","
        + "              \"text\": \"Keep this short - it is a button label\","
        + "              \"userUid\": \"1776b16b6542\","
        + "              \"editable\": true,"
        + "              \"enabled\": true,"
        + "              \"modifiedByUserUid\": \"2887c27c7653\""
        + "            }"
        + "          ]"
        + "        }"
        + "      ]"
        + "    }"
        + "  }"
        + "}";

    private MockWebServer mockWebServer;
    private StringsApi stringsApi;

    @Before
    public void setUp() throws Exception
    {
        mockWebServer = new MockWebServer();
        mockWebServer.start();

        ClientConfiguration config = DefaultClientConfiguration.builder().baseUrl(mockWebServer.url("/").url()).build();
        stringsApi = new StringsApiFactory().buildApi(new BearerAuthStaticTokenFilter("foo"), config);
    }

    @After
    public void tearDown() throws Exception
    {
        mockWebServer.shutdown();
    }

    private void assignResponse(int httpStatusCode, String body)
    {
        MockResponse response = new MockResponse()
                .setResponseCode(httpStatusCode)
                .setHeader(HttpHeaders.CONTENT_LENGTH, body.length())
                .setHeader(HttpHeaders.CONTENT_TYPE, "application/json; charset=utf-8")
                .setBody(body);

        mockWebServer.enqueue(response);
    }

    @Test
    public void testGetApiClass() throws Exception
    {
        assertEquals(StringsApi.class, new StringsApiFactory().getApiClass());
    }

    @Test
    public void testCreateStrings() throws Exception
    {
        assignResponse(HttpStatus.SC_OK, CREATE_STRINGS);

        CreatedStringsListPTO createdStringsListPTO = stringsApi.createStrings(PROJECT_UID, new StringsCreationPTO());
        assertNotNull(createdStringsListPTO);
        RecordedRequest request = mockWebServer.takeRequest();
        assertEquals("POST", request.getMethod());
        assertTrue(request.getPath().contains("/projects/" + PROJECT_UID));
    }

    @Test
    public void testCheckStatus() throws Exception
    {
        assignResponse(HttpStatus.SC_OK, ASYNC_PROCESSES);

        AsyncStatusResponsePTO asyncProcesses = stringsApi.checkStatus(PROJECT_UID, "process-uid");
        assertNotNull(asyncProcesses);
        RecordedRequest request = mockWebServer.takeRequest();
        assertEquals("GET", request.getMethod());
        assertTrue(request.getPath().contains("/projects/" + PROJECT_UID + "/processes/process-uid"));
    }

    @Test
    public void testGetSourceStrings() throws Exception
    {
        assignResponse(HttpStatus.SC_OK, SOURCE_STRINGS);

        SourceStringListPTO sourceStrings = stringsApi.getSourceStrings(PROJECT_UID, new GetSourceStringsCommandPTO());
        assertNotNull(sourceStrings);
        RecordedRequest request = mockWebServer.takeRequest();
        assertEquals("GET", request.getMethod());
        assertTrue(request.getPath().contains("/projects/" + PROJECT_UID + "/source-strings"));
    }

    @Test
    public void getSourceStringsPost() throws Exception
    {
        assignResponse(HttpStatus.SC_OK, SOURCE_STRINGS);

        SourceStringListPTO sourceStrings = stringsApi.getSourceStringsPost(PROJECT_UID, new GetSourceStringsCommandPTO());
        assertNotNull(sourceStrings);
        RecordedRequest request = mockWebServer.takeRequest();
        assertEquals("POST", request.getMethod());
        assertTrue(request.getPath().contains("/projects/" + PROJECT_UID + "/source-strings"));
    }

    @Test
    public void testGetTranslations() throws Exception
    {
        assignResponse(HttpStatus.SC_OK, TRANSLATIONS);

        ListResponse<TranslationsPTO> translations = stringsApi.getTranslations(PROJECT_UID, new TranslationsCommandPTO());
        assertNotNull(translations);
        RecordedRequest request = mockWebServer.takeRequest();
        assertEquals("GET", request.getMethod());
        assertTrue(request.getPath().contains("/projects/" + PROJECT_UID + "/translations"));
    }

    @Test
    public void testGetTranslationsPost() throws Exception
    {
        assignResponse(HttpStatus.SC_OK, TRANSLATIONS);

        ListResponse<TranslationsPTO> translations = stringsApi.getTranslationsPost(PROJECT_UID, new TranslationsCommandPTO());
        assertNotNull(translations);
        RecordedRequest request = mockWebServer.takeRequest();
        assertEquals("POST", request.getMethod());
        assertTrue(request.getPath().contains("/projects/" + PROJECT_UID + "/translations"));
    }

    @Test
    public void testGetStringInstructions() throws Exception
    {
        assignResponse(HttpStatus.SC_OK, STRING_INSTRUCTIONS);
        StringInstructionsCommandPTO command = new StringInstructionsCommandPTO(Collections.singletonList(INSTRUCTIONS_HASHCODE), true);
        InstructionPTO documentInstruction = InstructionPTO.builder()
            .type(InstructionType.DOCUMENT_INSTRUCTION)
            .createdDate(Date.from(Instant.parse("2022-06-10T11:50:29Z")))
            .text("Instruction from source file")
            .contentFileUri("original.yaml")
            .attachmentUrl("/api/translations/instructions/file?fileUri=original.yaml")
            .attachmentUri("2.txt")
            .attachmentContentType("text/plain")
            .userUid("1776b16b6542")
            .editable(false)
            .label("Document instruction")
            .enabled(true)
            .build();
        InstructionPTO stringInstruction = InstructionPTO.builder()
            .uid("398435541")
            .type(InstructionType.STRING_INSTRUCTION)
            .createdDate(Date.from(Instant.parse("2022-06-11T08:00:00Z")))
            .modifiedDate(Date.from(Instant.parse("2022-06-12T09:30:00Z")))
            .text("Keep this short - it is a button label")
            .userUid("1776b16b6542")
            .editable(true)
            .enabled(true)
            .modifiedByUserUid("2887c27c7653")
            .build();
        StringInstructionsPTO expected = new StringInstructionsPTO(INSTRUCTIONS_HASHCODE, Arrays.asList(documentInstruction, stringInstruction));

        ListResponse<StringInstructionsPTO> result = stringsApi.getStringInstructions(PROJECT_UID, command);

        RecordedRequest request = mockWebServer.takeRequest();
        assertEquals("POST", request.getMethod());
        assertEquals("/strings-api/v2/projects/" + PROJECT_UID + "/string-instructions", request.getPath());
        assertEquals(
            "{\"hashcodes\":[\"" + INSTRUCTIONS_HASHCODE + "\"],\"excludeDuplicatedStringInstructions\":true}",
            request.getBody().readUtf8()
        );
        assertEquals(1, result.getTotalCount());
        assertEquals(Collections.singletonList(expected), result.getItems());
    }

    @Test
    public void testGetStringInstructionsWithUnknownType() throws Exception
    {
        assignResponse(HttpStatus.SC_OK,
            "{\"response\":{\"code\":\"SUCCESS\",\"data\":{\"totalCount\":1,\"items\":["
                + "{\"hashcode\":\"" + INSTRUCTIONS_HASHCODE + "\",\"instructions\":[{\"type\":\"NEW_TYPE\",\"text\":\"New instruction\"}]}"
                + "]}}}");
        StringInstructionsCommandPTO command = new StringInstructionsCommandPTO(Collections.singletonList(INSTRUCTIONS_HASHCODE), true);
        InstructionPTO instruction = InstructionPTO.builder()
            .type("NEW_TYPE")
            .text("New instruction")
            .build();
        StringInstructionsPTO expected = new StringInstructionsPTO(INSTRUCTIONS_HASHCODE, Collections.singletonList(instruction));

        ListResponse<StringInstructionsPTO> result = stringsApi.getStringInstructions(PROJECT_UID, command);

        assertEquals(Collections.singletonList(expected), result.getItems());
    }
}
