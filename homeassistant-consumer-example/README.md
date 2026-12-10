# Home Assistant consumer example

This is a separate Spring Boot application that consumes `homeassistant-spring-boot-starter`.
It injects the starter's `HomeAssistantClient` and prints the current entity states.
The application configures only the Home Assistant URL and token; the starter owns
the HTTP client, request factory, timeouts, and authorization header.

Run it from the repository root with:

```sh
HOME_ASSISTANT_URL=http://homeassistant.local:8123 \
HOME_ASSISTANT_TOKEN=your-long-lived-access-token \
./gradlew :homeassistant-consumer-example:bootRun
```
