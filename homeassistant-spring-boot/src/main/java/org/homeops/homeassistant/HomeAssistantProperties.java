package org.homeops.homeassistant;

import java.net.URI;
import java.time.Duration;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "homeassistant")
public class HomeAssistantProperties {

    /** Base URL of the Home Assistant instance, for example http://homeassistant.local:8123. */
    private URI url = URI.create("http://localhost:8123");
    /** Long-lived access token. Leave empty only when the instance does not require authentication. */
    private String token = "";
    private Duration connectTimeout = Duration.ofSeconds(2);
    private Duration readTimeout = Duration.ofSeconds(5);

    public URI getUrl() { return url; }
    public void setUrl(URI url) { this.url = url; }
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    public Duration getConnectTimeout() { return connectTimeout; }
    public void setConnectTimeout(Duration connectTimeout) { this.connectTimeout = connectTimeout; }
    public Duration getReadTimeout() { return readTimeout; }
    public void setReadTimeout(Duration readTimeout) { this.readTimeout = readTimeout; }
}
