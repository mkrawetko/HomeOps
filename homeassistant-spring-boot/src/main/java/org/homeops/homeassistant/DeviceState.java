package org.homeops.homeassistant;

import java.time.Instant;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/** A read-only snapshot of a Home Assistant entity. */
@JsonIgnoreProperties(ignoreUnknown = true)
public record DeviceState(
        @JsonProperty("entity_id") String entityId,
        String state,
        Map<String, Object> attributes,
        @JsonProperty("last_changed") Instant lastChanged,
        @JsonProperty("last_updated") Instant lastUpdated) {
}
