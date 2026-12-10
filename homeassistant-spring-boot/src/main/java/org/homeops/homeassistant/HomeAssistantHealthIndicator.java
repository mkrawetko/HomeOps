package org.homeops.homeassistant;

import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;

public class HomeAssistantHealthIndicator implements HealthIndicator {
    private final HomeAssistantClient client;

    public HomeAssistantHealthIndicator(HomeAssistantClient client) {
        this.client = client;
    }

    @Override
    public Health health() {
        return client.isAvailable()
                ? Health.up().withDetail("service", "Home Assistant").build()
                : Health.down().withDetail("service", "Home Assistant").build();
    }
}
