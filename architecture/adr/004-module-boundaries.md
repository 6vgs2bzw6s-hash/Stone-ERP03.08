# ADR-004: Platform SDK Module Boundaries

Status: Accepted

## Context

A single shared library would become a high-coupling dependency with unclear ownership and change impact.

## Decision

Split the Platform SDK by technical capability: core, common, events, security, validation, audit, logging, observability, testing, and starter. Each module has one technical responsibility and a dedicated Java package rooted at `com.stoneerp.platform`.

## Consequences

Consumers select only the capabilities they need. Cross-cutting changes may span modules but must preserve the documented dependency direction.
