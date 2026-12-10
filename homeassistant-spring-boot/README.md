# Home Assistant Spring Boot integration

`homeassistant-spring-boot-starter` adds a read-only Home Assistant REST client and an Actuator health indicator.

```kotlin
implementation("org.homeops:homeassistant-spring-boot-starter:0.1.0-SNAPSHOT")
```

Configure the connection with:

```yaml
homeassistant:
  url: http://homeassistant.local:8123
  token: ${HOME_ASSISTANT_TOKEN}
  connect-timeout: 2s
  read-timeout: 5s
```

The client supports `getStates()`, `getState(entityId)`, and `isAvailable()`. Unknown entity IDs are reported as Spring's 404 exception. The integration does not expose write operations.
