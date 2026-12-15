plugins {
    id("homeops.base-java-library")
    id("homeops.java-use-junit5")
}

dependencies {
    api(project(":homeassistant-spring-boot"))
    implementation(platform("org.springframework.boot:spring-boot-dependencies:4.2.0"))

    testImplementation("org.springframework.boot:spring-boot-starter-test")
}
