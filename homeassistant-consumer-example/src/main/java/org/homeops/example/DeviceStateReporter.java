package org.homeops.example;

import org.homeops.homeassistant.HomeAssistantClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "homeassistant.example.report-on-startup", havingValue = "true", matchIfMissing = false)
public class DeviceStateReporter implements CommandLineRunner {
    private final HomeAssistantClient homeAssistant;

    public DeviceStateReporter(HomeAssistantClient homeAssistant) {
        this.homeAssistant = homeAssistant;
    }

    @Override
    public void run(String... args) {
        homeAssistant.getStates().forEach(state ->
                System.out.printf("%s: %s%n", state.entityId(), state.state()));
    }
}
