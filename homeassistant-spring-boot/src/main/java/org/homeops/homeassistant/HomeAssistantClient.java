package org.homeops.homeassistant;

import java.util.List;

/** Read-only client for the Home Assistant REST API. */
public interface HomeAssistantClient {

    List<DeviceState> getStates();

    /** @throws org.springframework.web.client.HttpClientErrorException.NotFound if the entity is unknown */
    DeviceState getState(String entityId);

    /** Returns whether the Home Assistant API responds successfully. */
    boolean isAvailable();
}
