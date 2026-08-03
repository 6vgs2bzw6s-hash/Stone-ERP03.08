plugins {
    id("stone.java-library")
}

description = "Test support contracts for the StoneERP Platform SDK."

dependencies {
    testImplementation(project(":platform:platform-core"))
    testImplementation(project(":platform:platform-common"))
    testImplementation(project(":platform:platform-events"))
    testImplementation(project(":platform:platform-security"))
    testImplementation(project(":platform:platform-validation"))
    testImplementation(project(":platform:platform-audit"))
    testImplementation(project(":platform:platform-logging"))
    testImplementation(project(":platform:platform-observability"))
    testImplementation(project(":platform:platform-starter"))
}
