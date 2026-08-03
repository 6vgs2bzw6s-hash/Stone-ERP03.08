# ADR-005: Platform SDK Dependency Rules

Status: Accepted

## Context

Module names alone do not prevent cycles or a gradual erosion of the Platform SDK's layering.

## Decision

Use the allowed dependency matrix as the normative dependency policy and enforce production package dependencies through ArchUnit tests in `platform-testing`. `platform-core` is independent; no production module may depend on `platform-testing`.

## Consequences

New dependencies require review against the matrix and may need a superseding ADR. Architecture tests must remain part of the standard build.
