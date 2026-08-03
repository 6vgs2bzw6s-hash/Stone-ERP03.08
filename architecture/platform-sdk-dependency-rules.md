# Platform SDK Dependency Rules

This document is the normative dependency policy for the StoneERP Platform SDK. It supplements the overview in [`docs/platform-sdk-architecture.md`](../docs/platform-sdk-architecture.md).

## Dependency diagram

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
    testing["platform-testing (test scope only)"] --> core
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

An arrow points from a consumer to a module it may depend on. Transitive dependency through a lower layer is preferred over a redundant direct dependency.

## Allowed dependency matrix

`✓` means a direct dependency is allowed. A blank cell means it is forbidden. `platform-testing` is test scope only.

| Consumer \ Dependency | Core | Common | Events | Security | Validation | Audit | Logging | Observability | Testing |
| --- | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| `platform-core` |  |  |  |  |  |  |  |  |  |
| `platform-common` | ✓ |  |  |  |  |  |  |  |  |
| `platform-events` | ✓ | ✓ |  |  |  |  |  |  |  |
| `platform-security` | ✓ | ✓ |  |  |  |  |  |  |  |
| `platform-validation` | ✓ | ✓ |  |  |  |  |  |  |  |
| `platform-audit` | ✓ | ✓ | ✓ |  |  |  |  |  |  |
| `platform-logging` | ✓ | ✓ |  |  |  |  |  |  |  |
| `platform-observability` | ✓ | ✓ |  |  |  |  | ✓ |  |  |
| `platform-testing` (test scope) | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |  |
| `platform-starter` | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |  |

## Forbidden dependencies

- Any dependency from a production platform module to `platform-testing`.
- Any dependency from `platform-core` to another Platform SDK module.
- Dependencies that create a cycle, including reverse dependencies from lower to higher layers.
- Dependencies between specialized modules unless the matrix explicitly permits them; for example, `platform-security` must not depend on `platform-events` or `platform-audit`.
- Business-domain modules, REST controllers, persistence adapters, and service orchestration in any Platform SDK module.
- `platform-starter` dependency on `platform-testing`.

The ArchUnit suite in `platform-testing` verifies the production package rules during test execution. Changes to the matrix require a corresponding ADR.
