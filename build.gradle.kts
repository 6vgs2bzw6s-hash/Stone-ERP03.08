plugins {
    base
    alias(libs.plugins.sonarqube)
    alias(libs.plugins.owasp.dependency.check)
}

group = "com.stoneerp"
version = "0.1.0-SNAPSHOT"

sonar {
    properties {
        property("sonar.projectKey", "stoneerp")
        property("sonar.projectName", "StoneERP")
        property("sonar.sourceEncoding", "UTF-8")
        property(
            "sonar.coverage.jacoco.xmlReportPaths",
            layout.buildDirectory.file("reports/jacoco/test/jacocoTestReport.xml").get().asFile.path,
        )
    }
}

dependencyCheck {
    failBuildOnCVSS = 7.0F
    format = "ALL"
}

tasks.wrapper {
    gradleVersion = libs.versions.gradle.get()
}
