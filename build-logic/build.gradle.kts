plugins {
    `kotlin-dsl`
}

group = "com.stoneerp.buildlogic"
version = "0.1.0-SNAPSHOT"

repositories {
    gradlePluginPortal()
    mavenCentral()
}

dependencies {
    implementation(libs.spotless.gradle.plugin)
    implementation(libs.spotbugs.gradle.plugin)
    implementation(libs.spring.boot.gradle.plugin)
    implementation(libs.spotbugs)
}
