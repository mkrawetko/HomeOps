# Home Assistant consumer example

This is a separate Spring Boot application that consumes `homeassistant-spring-boot-starter`.
It injects the starter's `HomeAssistantClient` and prints the current entity states.
The application configures only the Home Assistant URL and token; the starter owns
the HTTP client, request factory, timeouts, and authorization header.

The application listens on HTTP port `8080` by default. Its `GET /health` endpoint
returns `200 OK` with the body `UP`, which can be used as an ECS container or load
balancer health check. Configure the ECS container port as `8080` and point the
health check at `/health`. The port can be changed with Spring's `SERVER_PORT`
environment variable.

Run it from the repository root with:

```sh
HOME_ASSISTANT_URL=http://homeassistant.local:8123 \
HOME_ASSISTANT_TOKEN=your-long-lived-access-token \
./gradlew :homeassistant-consumer-example:bootRun
```

The project version defaults to `0.1.0-SNAPSHOT`. Override it for a build with
Gradle's `version` project property, for example:

```sh
./gradlew -Pversion=0.1.1 :homeassistant-consumer-example:jib
```

Jib uses the Temurin base image's available shell and utilities. To add tools
such as `less`, use a custom base image that installs them, then set that image
in this project's `jib.from.image` configuration. Jib's `extraDirectories`
configuration can copy shell startup files or scripts, but aliases only work
in shells that load those files and do not install commands such as `less`.
