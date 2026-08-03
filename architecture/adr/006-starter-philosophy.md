# ADR-006: Starter Philosophy

Status: Accepted

## Context

Services need a convenient integration point, but an all-encompassing shared dependency would hide costs and activate unwanted behavior.

## Decision

`platform-starter` is an opt-in composition boundary, not a place for business behavior or mandatory platform activation. It may aggregate approved production platform modules but must never depend on `platform-testing`.

## Consequences

The starter remains explicit and lightweight. Capabilities that are not appropriate for all consumers remain separate modules.
