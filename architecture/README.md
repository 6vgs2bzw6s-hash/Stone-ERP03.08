# Architecture Decisions

StoneERP records significant, long-lived technical decisions as Architecture Decision Records (ADRs). ADRs create a durable explanation of why a direction was selected, not just what was implemented.

## When to write an ADR

Create an ADR for decisions that affect multiple modules or teams, materially influence security, data, integrations, operations, or establish a convention that is costly to reverse.

## ADR lifecycle

1. Copy the agreed ADR template into `architecture/adr/` using a zero-padded sequence number, for example `0001-use-example.md`.
2. Describe the context, decision, alternatives, and consequences.
3. Review the ADR with the affected maintainers before implementation.
4. Mark its status as `Accepted` when approved. Do not rewrite accepted history; supersede it with a new ADR when the decision changes.

## Suggested template

```md
# ADR-0001: Short decision title

Status: Proposed

## Context

## Decision

## Alternatives considered

## Consequences
```

ADRs are intentionally not created until there is a concrete decision to record.
