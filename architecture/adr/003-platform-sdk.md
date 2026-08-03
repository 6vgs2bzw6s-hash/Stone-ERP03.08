# ADR-003: Platform SDK

Status: Accepted

## Context

Future StoneERP services need common technical integrations without sharing business capabilities or coupling directly to each other.

## Decision

Maintain a Platform SDK under `platform/` as small Gradle modules containing reusable cross-cutting technical contracts and integrations. Platform SDK modules must not contain business workflows, REST controllers, or service ownership logic.

## Consequences

Services can consume stable technical capabilities through explicit module dependencies. The SDK requires strict boundaries and compatibility discipline because it becomes shared infrastructure.
