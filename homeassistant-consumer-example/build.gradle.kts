plugins {
    id("homeops.base-java-application")
    id("homeops.base-spring-boot-service")
    id("com.google.cloud.tools.jib") version "3.5.6"
}

dependencies {
    implementation(project(":homeassistant-spring-boot-starter"))
}

jib {
    from {
        image = "eclipse-temurin:17.0.21.1_2-jre-jammy"
    }
    to {
        image = "mkrawetko/homeassistant-consumer-example"
        tags = setOf("${project.version}", "latest")
    }
}

