package org.homeops.example;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.equalTo;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.getRequestedFor;
import static com.github.tomakehurst.wiremock.client.WireMock.urlEqualTo;
import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.wireMockConfig;

import com.github.tomakehurst.wiremock.WireMockServer;
import org.homeops.homeassistant.HomeAssistantClient;
import org.homeops.homeassistant.HomeAssistantHealthIndicator;
import org.homeops.homeassistant.HomeAssistantProperties;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.web.client.RestClient;

@SpringBootTest(properties = "homeassistant.example.report-on-startup=false")
@AutoConfigureMockMvc
class HomeAssistantConsumerApplicationTests {
    private static final String ACCESS_TOKEN = "consumer-test-token";
    private static final WireMockServer wireMockServer = new WireMockServer(wireMockConfig().dynamicPort());

    @Autowired
    private HomeAssistantClient homeAssistantClient;

    @Autowired
    private HomeAssistantHealthIndicator healthIndicator;

    @Autowired
    private HomeAssistantProperties properties;

    @Autowired
    private RestClient restClient;

    @Autowired
    private MockMvc mockMvc;

    @BeforeAll
    static void startWireMock() {
        wireMockServer.start();
    }

    @AfterAll
    static void stopWireMock() {
        wireMockServer.stop();
    }

    @DynamicPropertySource
    static void configureHomeAssistant(DynamicPropertyRegistry registry) {
        registry.add("homeassistant.url", wireMockServer::baseUrl);
        registry.add("homeassistant.token", () -> ACCESS_TOKEN);
    }

    @BeforeEach
    void stubHomeAssistantStates() {
        wireMockServer.stubFor(get(urlEqualTo("/api/states"))
                .willReturn(aResponse()
                        .withHeader("Content-Type", "application/json")
                        .withBody("[{\"entity_id\":\"light.kitchen\",\"state\":\"on\",\"attributes\":{},\"last_changed\":\"2024-01-01T00:00:00Z\",\"last_updated\":\"2024-01-01T00:00:00Z\"}]")));
    }

    @Test
    void startsAndReceivesTheStarterManagedHomeAssistantClient() {
        assertThat(homeAssistantClient).isNotNull();
        assertThat(healthIndicator).isNotNull();
        assertThat(properties.getUrl().toString()).isEqualTo(wireMockServer.baseUrl());
        assertThat(restClient).isNotNull();
    }

    @Test
    void sendsRequestsThroughTheStarterConfiguredHttpClient() {
        var states = homeAssistantClient.getStates();

        assertThat(states).hasSize(1);
        assertThat(states.get(0).entityId()).isEqualTo("light.kitchen");
        assertThat(states.get(0).state()).isEqualTo("on");
        wireMockServer.verify(1, getRequestedFor(urlEqualTo("/api/states"))
                .withHeader("Authorization", equalTo("Bearer " + ACCESS_TOKEN)));
    }

    @Test
    void healthEndpointReportsThatTheApplicationIsRunning() throws Exception {
        mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get("/health"))
                .andExpect(status().isOk())
                .andExpect(content().string("UP"));
    }
}
