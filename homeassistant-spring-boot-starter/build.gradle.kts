dependencies {
    api(project(":homeassistant-spring-boot"))
    api(platform("org.springframework.boot:spring-boot-dependencies:4.2.0"))
    api("org.springframework.boot:spring-boot-starter-actuator")

    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.withType<Test>().configureEach {
    useJUnitPlatform()
}
