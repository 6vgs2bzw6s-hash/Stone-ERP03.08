pluginManagement {
    includeBuild("build-logic")

    repositories {
        gradlePluginPortal()
        mavenCentral()
    }
}

rootProject.name = "stone-erp"

include(
    ":platform:platform-core",
    ":platform:platform-common",
    ":platform:platform-events",
    ":platform:platform-security",
    ":platform:platform-validation",
    ":platform:platform-audit",
    ":platform:platform-logging",
    ":platform:platform-observability",
    ":platform:platform-testing",
    ":platform:platform-starter",
)

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        mavenCentral()
    }
}

// Service and platform projects will be included here as they are introduced.
