plugins {
    kotlin("jvm")
    id("com.gradleup.shadow")
}

dependencies {
    api(projects.penontonCore)
    api(projects.penontonApi.penontonApiMinestom)
}