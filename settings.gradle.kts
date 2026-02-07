rootProject.name = "settlement-system"

include("api-service")
include("processor-service")

pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
    }
}