plugins {
    kotlin("jvm")
    id("com.gradleup.shadow")
    `maven-publish`
}

dependencies {
    api(projects.penontonApi.penontonApiCommon)
    api("com.github.Thebjoredcraft.kotlin-commons:kcoms-api-paper:1.1.7")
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