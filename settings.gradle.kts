pluginManagement {
    repositories {
        gradlePluginPortal()
        maven("https://repo.papermc.io/repository/maven-public/")
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")
rootProject.name = "penonton"

include("penonton-api:penonton-api-common")
include("penonton-api:penonton-api-paper")
include("penonton-api:penonton-api-minestom")
include("penonton-core")
include("penonton-runtime:penonton-runtime-paper")
include("penonton-runtime:penonton-runtime-minestom")