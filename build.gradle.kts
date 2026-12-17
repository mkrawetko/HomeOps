allprojects {
    group = "org.homeops"
    version = providers.gradleProperty("version").getOrElse("0.1.0-SNAPSHOT")
}
