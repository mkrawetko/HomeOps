package org.homeops.homeassistant;

import java.util.List;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.client.RestClient;

final class HomeAssistantRestClient implements HomeAssistantClient {
    private static final ParameterizedTypeReference<List<DeviceState>> STATES_TYPE =
            new ParameterizedTypeReference<>() {};
    private final RestClient restClient;

    HomeAssistantRestClient(RestClient restClient) {
        this.restClient = restClient;
    }

    @Override
    public List<DeviceState> getStates() {
        List<DeviceState> states = restClient.get().uri("/api/states").retrieve().body(STATES_TYPE);
        return states == null ? List.of() : List.copyOf(states);
    }

    @Override
    public DeviceState getState(String entityId) {
        if (entityId == null || entityId.isBlank()) {
            throw new IllegalArgumentException("entityId must not be blank");
        }
        return restClient.get().uri("/api/states/{entityId}", entityId)
                .retrieve().body(DeviceState.class);
    }

    @Override
    public boolean isAvailable() {
        try {
            restClient.get().uri("/api/").retrieve().toBodilessEntity();
            return true;
        } catch (org.springframework.web.client.RestClientException exception) {
            return false;
        }
    }
}
