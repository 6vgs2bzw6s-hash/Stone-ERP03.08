# Contributing to StoneERP

## Scope

StoneERP is currently an empty monorepo foundation. Do not add business behavior, services, schemas, or deployment targets without an approved design and a clearly scoped change.

## Before opening a pull request

1. Use JDK 21 and run `./gradlew build` (or `gradlew.bat build` on Windows).
2. Keep changes focused; separate infrastructure, documentation, and service work when practical.
3. Add or update documentation and architecture decisions when the change affects shared conventions.
4. Do not commit secrets, generated build output, or local environment files.

## Pull requests

Describe the problem, the chosen approach, and validation performed. Request review from the owners specified in [`.github/CODEOWNERS`](.github/CODEOWNERS). CI must pass before merging.

## Architecture decisions

Use the ADR process described in [`architecture/README.md`](architecture/README.md) for decisions that affect multiple modules, integrations, security, operations, or long-term technical direction.
