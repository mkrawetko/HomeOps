plugins {
    id("org.cyclonedx.bom") version "3.6.1"
}

allprojects {
    group = "org.homeops"
    version = providers.gradleProperty("version").getOrElse("0.1.0-SNAPSHOT")
}
