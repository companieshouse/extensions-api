package uk.gov.companieshouse.extensions.api.happy_path;

import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import uk.gov.companieshouse.extensions.api.helpers.AbstractIntegrationTest;
import uk.gov.companieshouse.extensions.api.helpers.TstDataBuilder;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class TestNewRequest extends AbstractIntegrationTest {

    @Test
    void postNewRequest() throws Exception {
        this.mockMvc.perform(
            post("/company/10000027/extensions/requests")
                .contentType(MediaType.APPLICATION_JSON)
                .content(TstDataBuilder.getExtensionCreateRequest())
            )
            .andDo(print())
            .andExpect(status().isCreated())
        ;
        //TODO: Check mongo data correct
    }
}
