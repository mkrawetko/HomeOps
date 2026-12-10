package org.homeops.homeassistant;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.boot.health.contributor.Status;

class HomeAssistantHealthIndicatorTests {

    @Test
    void reportsUpWhenHomeAssistantIsAvailable() {
        HomeAssistantHealthIndicator indicator = new HomeAssistantHealthIndicator(client(true));

        var health = indicator.health();

        assertEquals(Status.UP, health.getStatus());
        assertEquals("Home Assistant", health.getDetails().get("service"));
    }

    @Test
    void reportsDownWhenHomeAssistantIsUnavailable() {
        HomeAssistantHealthIndicator indicator = new HomeAssistantHealthIndicator(client(false));

        var health = indicator.health();

        assertEquals(Status.DOWN, health.getStatus());
        assertEquals("Home Assistant", health.getDetails().get("service"));
    }

    private HomeAssistantClient client(boolean available) {
        return new HomeAssistantClient() {
            @Override public List<DeviceState> getStates() { return List.of(); }
            @Override public DeviceState getState(String entityId) { return null; }
            @Override public boolean isAvailable() { return available; }
        };
    }
}
