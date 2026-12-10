package org.homeops.homeassistant;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withStatus;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

import java.time.Instant;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

class HomeAssistantRestClientTests {
    private MockRestServiceServer server;
    private HomeAssistantRestClient client;

    @BeforeEach
    void setUp() {
        RestClient.Builder builder = RestClient.builder().baseUrl("http://homeassistant.test");
        server = MockRestServiceServer.bindTo(builder).build();
        client = new HomeAssistantRestClient(builder.build());
    }

    @AfterEach
    void verifyRequests() {
        server.verify();
    }

    @Test
    void getsAndDeserializesAllStates() {
        server.expect(requestTo("http://homeassistant.test/api/states"))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withSuccess("""
                        [{"entity_id":"sensor.temperature","state":"21.5",
                          "attributes":{"unit_of_measurement":"°C"},
                          "last_changed":"2025-01-02T03:04:05Z",
                          "last_updated":"2025-01-02T03:05:05Z","ignored":"value"}]
                        """, MediaType.APPLICATION_JSON));

        List<DeviceState> states = client.getStates();

        assertEquals(1, states.size());
        DeviceState state = states.get(0);
        assertEquals("sensor.temperature", state.entityId());
        assertEquals("21.5", state.state());
        assertEquals("°C", state.attributes().get("unit_of_measurement"));
        assertEquals(Instant.parse("2025-01-02T03:04:05Z"), state.lastChanged());
    }

    @Test
    void getsAnIndividualStateAndEncodesEntityIdAsPathSegment() {
        server.expect(requestTo("http://homeassistant.test/api/states/sensor.living%20room"))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withSuccess("""
                        {"entity_id":"sensor.living room","state":"on","attributes":{}}
                        """, MediaType.APPLICATION_JSON));

        assertEquals("on", client.getState("sensor.living room").state());
    }

    @Test
    void rejectsBlankEntityIdsBeforeMakingARequest() {
        assertThrows(IllegalArgumentException.class, () -> client.getState("  "));
    }

    @Test
    void propagatesNotFoundForUnknownEntity() {
        server.expect(requestTo("http://homeassistant.test/api/states/sensor.missing"))
                .andRespond(withStatus(HttpStatus.NOT_FOUND));

        assertThrows(HttpClientErrorException.NotFound.class, () -> client.getState("sensor.missing"));
    }

    @Test
    void reportsAvailabilityFromApiResponse() {
        server.expect(requestTo("http://homeassistant.test/api/"))
                .andRespond(withSuccess());
        server.expect(requestTo("http://homeassistant.test/api/"))
                .andRespond(withStatus(HttpStatus.SERVICE_UNAVAILABLE));

        assertTrue(client.isAvailable());
        assertFalse(client.isAvailable());
    }
}
