rootProject.name = "scope-cache"

pluginManagement {
    repositories {
        maven(url = "https://artifacts.itemis.cloud/repository/maven-mps")
        gradlePluginPortal()
    }
}

plugins {
    id("com.gradleup.nmcp.settings").version("1.6.1")
}

nmcpSettings {
    centralPortal {
        username = providers.gradleProperty("sonatypeCentralUsername")
        password = providers.gradleProperty("sonatypeCentralPassword")
        publishingType = "USER_MANAGED"
    }
}
