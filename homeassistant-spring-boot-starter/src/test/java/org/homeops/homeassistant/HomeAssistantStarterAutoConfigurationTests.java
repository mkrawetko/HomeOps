package org.homeops.homeassistant;

import static org.assertj.core.api.Assertions.assertThat;

import java.net.URI;
import java.time.Duration;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.web.client.RestClient;

class HomeAssistantStarterAutoConfigurationTests {
    private final ApplicationContextRunner contextRunner = new ApplicationContextRunner()
            .withConfiguration(AutoConfigurations.of(HomeAssistantAutoConfiguration.class));

    @Test
    void createsClientAndHealthIndicatorAndBindsConfiguration() {
        contextRunner
                .withPropertyValues(
                        "homeassistant.url=http://ha.example:8123",
                        "homeassistant.token=test-token",
                        "homeassistant.connect-timeout=3s",
                        "homeassistant.read-timeout=7s")
                .run(context -> {
                    assertThat(context).hasSingleBean(HomeAssistantProperties.class);
                    assertThat(context).hasSingleBean(RestClient.class);
                    assertThat(context).hasSingleBean(HomeAssistantClient.class);
                    assertThat(context).hasSingleBean(HomeAssistantHealthIndicator.class);

                    HomeAssistantProperties properties = context.getBean(HomeAssistantProperties.class);
                    assertThat(properties.getUrl()).isEqualTo(URI.create("http://ha.example:8123"));
                    assertThat(properties.getToken()).isEqualTo("test-token");
                    assertThat(properties.getConnectTimeout()).isEqualTo(Duration.ofSeconds(3));
                    assertThat(properties.getReadTimeout()).isEqualTo(Duration.ofSeconds(7));
                });
    }

    @Test
    void backsOffWhenTheApplicationProvidesItsOwnClient() {
        HomeAssistantClient customClient = new HomeAssistantClient() {
            @Override public java.util.List<DeviceState> getStates() { return java.util.List.of(); }
            @Override public DeviceState getState(String entityId) { return null; }
            @Override public boolean isAvailable() { return true; }
        };

        contextRunner
                .withBean(HomeAssistantClient.class, () -> customClient)
                .run(context -> {
                    assertThat(context).hasSingleBean(HomeAssistantClient.class);
                    assertThat(context.getBean(HomeAssistantClient.class)).isSameAs(customClient);
                    assertThat(context).hasSingleBean(HomeAssistantHealthIndicator.class);
                });
    }
}
