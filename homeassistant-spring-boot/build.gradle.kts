plugins {
    id("homeops.base-java-library")
    id("homeops.java-use-junit5")
}

dependencies {
    implementation(platform("org.springframework.boot:spring-boot-dependencies:4.2.0"))
    annotationProcessor(platform("org.springframework.boot:spring-boot-dependencies:4.2.0"))
    api("org.springframework.boot:spring-boot-autoconfigure")
    api("org.springframework:spring-web")
    implementation("org.springframework.boot:spring-boot-starter-jackson")
    api("org.springframework.boot:spring-boot-health")
    annotationProcessor("org.springframework.boot:spring-boot-configuration-processor")

    testImplementation("org.springframework.boot:spring-boot-starter-test")
}
