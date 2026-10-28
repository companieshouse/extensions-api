package uk.gov.companieshouse.extensions.api.helpers;


import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.function.Supplier;
import org.bson.Document;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.web.WebAppConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.mongodb.MongoDBContainer;
import uk.gov.companieshouse.api.handler.filetransfer.InternalFileTransferClient;

@SpringBootTest
@WebAppConfiguration
@Testcontainers
@TestPropertySource(locations = "classpath:it/itest.properties")
public abstract class AbstractIntegrationTest {
    // COMMON CONSTANTS
    protected static final String EXTENSIONS_COLLECTION_NAME = "extension_requests";

    // Infrastructure
    @Container
    @ServiceConnection
    static MongoDBContainer mongo =
        new MongoDBContainer("mongo:7.0");
    @Autowired
    protected MongoTemplate mongoTemplate;
    @Autowired
    private WebApplicationContext webApplicationContext;

    // Common external dependencies
    @MockitoBean(name = "internalFileTransferClient")
    private Supplier<InternalFileTransferClient> internalFileTransferClientSupplier;

    // Available to integration tests
    protected MockMvc mockMvc;
    protected InternalFileTransferClient internalFileTransferClient;
    protected final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void integrationTestSetup() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

        internalFileTransferClient = mock(InternalFileTransferClient.class);
        when(internalFileTransferClientSupplier.get()).thenReturn(internalFileTransferClient);
    }

    @AfterEach
    void cleanDatabase() {
        mongoTemplate.getCollectionNames()
            .forEach(collection ->
                mongoTemplate.getCollection(collection)
                    .deleteMany(new Document())
            );
    }
}
