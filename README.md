# StoneERP

StoneERP is a Java 21, Spring Boot 3 monorepo.

This repository currently contains only the shared repository foundation. Business services, application code, and domain logic will be introduced in later milestones.

## Layout

- `architecture/` — architecture decision records and technical design material.
- `contracts/` — API and integration contracts.
- `deployment/` — deployment manifests and operational configuration.
- `docs/` — project documentation.
- `frontend/` — frontend applications and shared UI assets.
- `platform/` — shared platform components and build conventions.
- `schemas/` — data and message schemas.
- `services/` — backend services.
- `tests/` — cross-service and end-to-end tests.
- `tools/` — development and automation tooling.

## Prerequisites

- JDK 21

## Build

```shell
./gradlew build
```

On Windows, run `gradlew.bat build`.

The root build intentionally has no business-service subprojects yet, so the command validates the repository-level build configuration only.
