plugins {
    id("org.springframework.boot")
    id("stone.java-library")
}

dependencies {
    add("implementation", platform(libs.spring.boot.dependencies))
}
