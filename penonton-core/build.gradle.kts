plugins {
    kotlin("jvm")
    id("com.gradleup.shadow")
}

dependencies {
    api(projects.penontonApi.penontonApiCommon)
}