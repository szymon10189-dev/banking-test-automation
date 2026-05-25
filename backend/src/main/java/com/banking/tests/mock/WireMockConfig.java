package com.banking.tests.mock;

import com.github.tomakehurst.wiremock.WireMockServer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.wireMockConfig;

@Configuration
public class WireMockConfig {

    @Bean(destroyMethod = "stop")
    public WireMockServer wireMockServer() {
        WireMockServer server = new WireMockServer(wireMockConfig().port(8089));
        server.start();
        registerPersonStubs(server);
        registerAccountStubs(server);
        registerTransactionStubs(server);
        return server;
    }

    private void registerPersonStubs(WireMockServer server) {
        // Error: missing firstName (priority 1)
        server.stubFor(post(urlEqualTo("/api/persons"))
                .atPriority(1)
                .withRequestBody(matchingJsonPath("$.firstName", absent()))
                .willReturn(aResponse()
                        .withStatus(400)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"error\": \"firstName is required\"}")));

        // Error: invalid email format (priority 1)
        server.stubFor(post(urlEqualTo("/api/persons"))
                .atPriority(1)
                .withRequestBody(matchingJsonPath("$.email",
                        notMatching("^[a-zA-Z0-9._%+\\-]+@[a-zA-Z0-9.\\-]+\\.[a-zA-Z]{2,}$")))
                .willReturn(aResponse()
                        .withStatus(400)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"error\": \"email format is invalid\"}")));

        // Success: create person (priority 5)
        server.stubFor(post(urlEqualTo("/api/persons"))
                .atPriority(5)
                .willReturn(aResponse()
                        .withStatus(201)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"id\": \"abc-123\", \"message\": \"Person created successfully\"}")));

        // Success: get person by id
        server.stubFor(get(urlPathMatching("/api/persons/.*"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"id\": \"abc-123\", \"firstName\": \"John\", \"lastName\": \"Doe\"}")));
    }

    private void registerAccountStubs(WireMockServer server) {
        // Error: negative initialBalance (priority 1)
        server.stubFor(post(urlEqualTo("/api/accounts"))
                .atPriority(1)
                .withRequestBody(matchingJsonPath("$[?(@.initialBalance < 0)]"))
                .willReturn(aResponse()
                        .withStatus(400)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"error\": \"initialBalance must be non-negative\"}")));

        // Success: create account (priority 5)
        server.stubFor(post(urlEqualTo("/api/accounts"))
                .atPriority(5)
                .willReturn(aResponse()
                        .withStatus(201)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"id\": \"acc-456\", \"message\": \"Account created successfully\"}")));

        // Success: get account by id
        server.stubFor(get(urlPathMatching("/api/accounts/.*"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"id\": \"acc-456\", \"accountType\": \"SAVINGS\", \"currency\": \"USD\"}")));
    }

    private void registerTransactionStubs(WireMockServer server) {
        // Error: TRANSFER with missing toAccount (priority 1)
        server.stubFor(post(urlEqualTo("/api/transactions"))
                .atPriority(1)
                .withRequestBody(matchingJsonPath("$[?(@.transactionType == 'TRANSFER')]"))
                .withRequestBody(matchingJsonPath("$.toAccount", absent()))
                .willReturn(aResponse()
                        .withStatus(400)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"error\": \"toAccount is required for TRANSFER\"}")));

        // Success: create transaction (priority 5)
        server.stubFor(post(urlEqualTo("/api/transactions"))
                .atPriority(5)
                .willReturn(aResponse()
                        .withStatus(201)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"id\": \"txn-789\", \"message\": \"Transaction created successfully\"}")));
    }
}
