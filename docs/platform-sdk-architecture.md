# Platform SDK Architecture

The StoneERP Platform SDK is a set of technical, cross-cutting modules for use by future services. It contains no business capabilities, service endpoints, or identity-management implementation.

The normative dependency diagram, matrix, and forbidden dependency policy are maintained in [`architecture/platform-sdk-dependency-rules.md`](../architecture/platform-sdk-dependency-rules.md). Package and release rules are documented in [package naming](platform-sdk-package-naming.md) and [versioning](platform-sdk-versioning.md).

## Dependency graph

```mermaid
graph TD
    core["platform-core"]
    common["platform-common"] --> core
    events["platform-events"] --> common
    security["platform-security"] --> common
    validation["platform-validation"] --> common
    audit["platform-audit"] --> events
    audit --> common
    logging["platform-logging"] --> common
    observability["platform-observability"] --> logging
    observability --> common
    testing["platform-testing"] --> core
    testing --> common
    testing --> events
    testing --> security
    testing --> validation
    testing --> audit
    testing --> logging
    testing --> observability
    starter["platform-starter"] --> core
    starter --> common
    starter --> events
    starter --> security
    starter --> validation
    starter --> audit
    starter --> logging
    starter --> observability
```

Arrows point from the dependent module to the module it may consume. The graph defines permitted architectural dependencies, not currently declared Gradle dependencies; implementation work must add only the dependencies it needs.

## Module responsibilities and dependency rules

| Module | Responsibility | Allowed production-module dependencies |
| --- | --- | --- |
| `platform-core` | Foundational technical contracts and primitives. | None |
| `platform-common` | Shared non-domain types and utilities. | `platform-core` |
| `platform-events` | Event metadata, envelopes, and integration contracts. | `platform-core`, `platform-common` |
| `platform-security` | Security-context and authorization integration contracts; not identity management. | `platform-core`, `platform-common` |
| `platform-validation` | Cross-cutting validation integration contracts; not business rules. | `platform-core`, `platform-common` |
| `platform-audit` | Audit contracts and audit-event integration abstractions. | `platform-core`, `platform-common`, `platform-events` |
| `platform-logging` | Structured logging conventions and integration contracts. | `platform-core`, `platform-common` |
| `platform-observability` | Metrics, tracing, and diagnostics integration contracts. | `platform-core`, `platform-common`, `platform-logging` |
| `platform-testing` | Test fixtures and platform integration-test support. | Any production platform module; test scope only |
| `platform-starter` | Opt-in composition entry point for approved platform capabilities. | Any production platform module except `platform-testing` |

## Boundary rules

- Production platform modules must never depend on `platform-testing`.
- `platform-core` must remain dependency-free within the Platform SDK.
- No module may create a cyclic dependency.
- Platform modules expose cross-cutting technical capabilities only; business domain models and service orchestration belong in service modules.
- Actual Gradle dependencies must be introduced only when an implementation requires them and must conform to this graph.
