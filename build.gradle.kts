import com.specificlanguages.mps.MainBuild

plugins {
    id("com.specificlanguages.mps") version "2.1.0"
    `maven-publish`
    signing
    id("com.gradleup.nmcp") version "1.6.1"
    id("com.gradleup.nmcp.aggregation") version "1.6.1"
}

repositories {
    maven(url = "https://artifacts.itemis.cloud/repository/maven-mps")
    mavenCentral()
}

dependencies {
    mps("com.jetbrains:mps:2026.1")
    jbr("com.jetbrains.mps:mps-jbr:2026.1")
}

mpsDefaults {
    javaLauncher = jbrToolchain.javaLauncher
}

group = "com.specificlanguages.scope-cache"
version = "9.0.0"

// Empty jar for fulfilling Maven Central requirements
val sourcesJar = tasks.register("sourcesJar", Jar::class) {
    archiveClassifier = "sources"
}

// Empty jar for fulfilling Maven Central requirements
val javadocJar = tasks.register("javadocJar", Jar::class) {
    archiveClassifier = "javadoc"
}

val mainBuild = mpsBuilds.create<MainBuild>("main") {
    buildFile = layout.projectDirectory.file("build.xml")
    buildSolutionDescriptor = layout.projectDirectory.file("solutions/com.spclngs.scopecache.build/com.spclngs.scopecache.build.msd")
    buildArtifactsDirectory = layout.buildDirectory.dir("artifacts/com.spclngs.scope-cache")
}

publishing {
    publications {
        register<MavenPublication>("mpsPlugin") {
            from(components["mps"])

            // Put resolved versions of dependencies into POM files -- uncomment as soon as we have any dependencies
            // versionMapping { usage("java-runtime") { fromResolutionOf("generation") } }

            artifact(sourcesJar)
            artifact(javadocJar)

            pom {
                val repo = "specificlanguages/scope-cache"
                name = "${project.group}:${project.name}"
                description = "A scope cache for JetBrains MPS"
                url = "https://github.com/$repo"

                scm {
                    connection = "scm:git:git://github.com/$repo.git"
                    developerConnection = "scm:git:ssh://github.com:$repo.git"
                    url = "https://github.com/$repo"
                }

                licenses {
                    license {
                        name = "The Apache Software License, Version 2.0"
                        url = "http://www.apache.org/licenses/LICENSE-2.0.txt"
                    }
                }

                developers {
                    developer {
                        name = "Sergej Koščejev"
                        email = "sergej@koscejev.cz"
                    }
                }
            }
        }
    }
}

signing {
    sign(publishing.publications)
}

nmcpAggregation {
    centralPortal {
        username = providers.gradleProperty("sonatypeCentralUsername")
        password = providers.gradleProperty("sonatypeCentralPassword")
        publishingType = "USER_MANAGED"
    }
}

dependencies {
    nmcpAggregation(project)
}
