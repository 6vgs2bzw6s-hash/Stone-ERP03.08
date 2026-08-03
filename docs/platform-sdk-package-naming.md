# Platform SDK Package Naming

All production Platform SDK packages begin with:

```text
com.stoneerp.platform
```

Each module owns exactly one immediate package segment:

| Module | Root package |
| --- | --- |
| `platform-core` | `com.stoneerp.platform.core` |
| `platform-common` | `com.stoneerp.platform.common` |
| `platform-events` | `com.stoneerp.platform.events` |
| `platform-security` | `com.stoneerp.platform.security` |
| `platform-validation` | `com.stoneerp.platform.validation` |
| `platform-audit` | `com.stoneerp.platform.audit` |
| `platform-logging` | `com.stoneerp.platform.logging` |
| `platform-observability` | `com.stoneerp.platform.observability` |
| `platform-testing` | `com.stoneerp.platform.testing` |
| `platform-starter` | `com.stoneerp.platform.starter` |

Subpackages use lowercase, singular technical nouns when possible, for example `com.stoneerp.platform.events.contract`. Do not create generic `util`, `shared`, `base`, or `internal` packages across module boundaries. Internal implementation packages, once needed, must remain below the owning module root and must not be consumed by other modules.
