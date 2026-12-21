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
        image = "eclipse-temurin:25.0.5.1_2-jre-jammy"
    }
    to {
        image = "mkrawetko/homeassistant-consumer-example"
        tags = setOf("${project.version}", "latest")
    }
}

