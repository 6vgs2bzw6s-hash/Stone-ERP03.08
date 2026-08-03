# ADR-007: Platform SDK Evolution

Status: Accepted

## Context

The Platform SDK will evolve as services and integrations are introduced. Uncontrolled changes could break multiple consumers simultaneously.

## Decision

Apply Semantic Versioning to publishable Platform SDK modules, preserve binary and source compatibility within a major version where practical, and use ADRs for material changes to boundaries, dependency policy, or starter behavior.

## Consequences

Breaking changes require a major version and documented migration path. Additive capabilities are released independently where module boundaries allow.
