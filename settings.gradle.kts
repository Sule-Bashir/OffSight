pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        // Add LEAP repository
        maven { url = uri("https://repo.liquid.ai/repository/maven-public/") }
    }
}

rootProject.name = "OffSight"
include(":app")
