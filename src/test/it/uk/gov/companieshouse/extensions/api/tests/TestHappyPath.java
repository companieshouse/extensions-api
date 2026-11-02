package uk.gov.companieshouse.extensions.api.tests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.JsonNode;
import java.time.ZoneOffset;
import java.util.List;
import org.bson.Document;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MvcResult;
import uk.gov.companieshouse.extensions.api.helpers.AbstractIntegrationTest;
import uk.gov.companieshouse.extensions.api.helpers.TstDataBuilder;

class TestHappyPath extends AbstractIntegrationTest {

    private static final String MOCK_REQUEST_MONGO_ID = "012345670123456701234567";
    private static final Integer COMPANY_NUMBER = 12345678;
    private static final String COMPANY_NUMBER_STR = COMPANY_NUMBER.toString();

    @Test
    void postNewRequest() throws Exception {
        // Make request
        MvcResult result = this.mockMvc.perform(
            post("/company/12345678/extensions/requests")
                .contentType(MediaType.APPLICATION_JSON)
                .content(TstDataBuilder.getExtensionCreateRequest())
            )
            .andExpect(status().isCreated())
            .andReturn()
        ;

        // Check result
        String resultBodyString = result.getResponse().getContentAsString();
        System.out.println(resultBodyString);
        JsonNode body = objectMapper.readTree(resultBodyString);
        assertThat(body.get("companyNumber").asInt()).isEqualTo(COMPANY_NUMBER);
        assertThat(body.get("accounting_period_start_on").asText()).isEqualTo(TstDataBuilder.DEFAULT_ACCOUNTING_PERIOD_START_ON);
        assertThat(body.get("accounting_period_end_on").asText()).isEqualTo(TstDataBuilder.DEFAULT_ACCOUNTING_PERIOD_END_ON);
        String mongoID = body.get("id").asText();
        assertThat(body.get("links").get("self").asText()).isEqualTo("/company/" + COMPANY_NUMBER + "/extensions/requests/" + mongoID);
        assertThat(body.get("status").asText()).isEqualTo("OPEN");
        assertThat(body.get("reasons")).isNotNull().isEmpty();

        // Check mongo updated
        List<Document> documents = this.mongoTemplate.findAll(Document.class, EXTENSIONS_COLLECTION_NAME);
        assertThat(documents)
            .withFailMessage("Precondition failed: " + documents.size() + " documents, require 1 - cannot continue test")
            .hasSize(1);
        Document document = documents.getFirst();
        System.out.println(document);
        assertThat(document.getString("companyNumber")).isEqualTo(COMPANY_NUMBER.toString());
        assertThat(
            document.getDate("accountingPeriodStartOn").toInstant().atZone(ZoneOffset.UTC).toLocalDate()
        ).hasToString(TstDataBuilder.DEFAULT_ACCOUNTING_PERIOD_START_ON);
        assertThat(
            document.getDate("accountingPeriodEndOn").toInstant().atZone(ZoneOffset.UTC).toLocalDate()
        ).hasToString(TstDataBuilder.DEFAULT_ACCOUNTING_PERIOD_END_ON);
        assertThat(
            document.get("links", Document.class).get("linksMap", Document.class).getString("self")
        ).isEqualTo("/company/" + COMPANY_NUMBER + "/extensions/requests/" + mongoID);
        assertThat(document.getString("status")).isEqualTo("OPEN");
        assertThat(document.getList("reasons", Document.class)).isNotNull().isEmpty();
    }

    @Test
    void postNewReason() throws Exception {

        // Load Request into mongo
        mongoTemplate.insert(TstDataBuilder.getMongoEmptyRequest(MOCK_REQUEST_MONGO_ID, COMPANY_NUMBER_STR), EXTENSIONS_COLLECTION_NAME);

    }
}
