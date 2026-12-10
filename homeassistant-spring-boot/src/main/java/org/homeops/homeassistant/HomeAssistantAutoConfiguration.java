package org.homeops.homeassistant;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

@AutoConfiguration
@ConditionalOnClass(RestClient.class)
@EnableConfigurationProperties(HomeAssistantProperties.class)
public class HomeAssistantAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    RestClient homeAssistantRestClient(HomeAssistantProperties properties) {
        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(properties.getConnectTimeout());
        requestFactory.setReadTimeout(properties.getReadTimeout());

        RestClient.Builder builder = RestClient.builder()
                .baseUrl(properties.getUrl().toString())
                .requestFactory(requestFactory);
        if (properties.getToken() != null && !properties.getToken().isBlank()) {
            builder.defaultHeader("Authorization", "Bearer " + properties.getToken());
        }
        return builder.build();
    }

    @Bean
    @ConditionalOnMissingBean(HomeAssistantClient.class)
    HomeAssistantClient homeAssistantClient(RestClient homeAssistantRestClient) {
        return new HomeAssistantRestClient(homeAssistantRestClient);
    }

    @Bean
    @ConditionalOnClass(name = "org.springframework.boot.health.contributor.HealthIndicator")
    @ConditionalOnMissingBean(HomeAssistantHealthIndicator.class)
    HomeAssistantHealthIndicator homeAssistantHealthIndicator(HomeAssistantClient client) {
        return new HomeAssistantHealthIndicator(client);
    }
}
