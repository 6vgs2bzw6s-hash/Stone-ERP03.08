import org.gradle.api.tasks.compile.JavaCompile

plugins {
    `java-library`
    id("stone.code-quality")
    id("stone.testing")
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(libs.versions.java.get().toInt())
    }
    withSourcesJar()
    withJavadocJar()
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.release = libs.versions.java.get().toInt()
}
