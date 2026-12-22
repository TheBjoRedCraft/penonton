plugins {
    kotlin("jvm")
    id("com.gradleup.shadow")
    `maven-publish`
}

dependencies {
    api(projects.penontonApi.penontonApiCommon)
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            artifactId = project.name
            version = project.version.toString()
            from(components["java"])
        }
    }
}