import org.cyclonedx.gradle.CyclonedxDirectTask
import org.cyclonedx.model.Component

plugins {
    id("homeops.base-java-application")
    id("homeops.base-spring-boot-service")
    id("com.google.cloud.tools.jib") version "3.5.6"
}

tasks.named<CyclonedxDirectTask>("cyclonedxDirectBom") {
    projectType = Component.Type.APPLICATION
    includeConfigs = listOf("compileClasspath", "runtimeClasspath")
    failOnUnresolvedDependencies = true
    jsonOutput.set(layout.buildDirectory.file("reports/sbom/application.cdx.json"))
}

dependencies {
    implementation(project(":homeassistant-spring-boot-starter"))
    implementation("org.springframework.boot:spring-boot-starter-webmvc")
    testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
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

