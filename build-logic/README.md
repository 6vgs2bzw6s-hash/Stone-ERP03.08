# StoneERP Build Logic

This included build contains the convention plugins that establish engineering standards for future modules.

- `stone.java-library` configures Java 21 libraries, source artifacts, quality checks, and testing.
- `stone.spring-service` composes the Java-library standard with Spring Boot and its dependency platform.
- `stone.code-quality` configures Spotless, Checkstyle, PMD, and SpotBugs.
- `stone.testing` configures JUnit 5, Mockito, Testcontainers, ArchUnit, and JaCoCo reporting.

Future Spring Boot service modules should apply only:

```kotlin
plugins {
    id("stone.spring-service")
}
```
