# Platform Core

`platform-core` is the dependency-free foundation of the StoneERP Platform SDK. It contains only technical primitives that are stable enough to be shared by every other platform module and future service.

## Provided primitives

- **Identifiers** — `Identifier<T>` provides a type-safe, UUID-backed identifier contract. `UuidIdentifier<T>` is an immutable record with creation, parsing, value equality, and Java serialization support. The generic type is a compile-time marker; UUID value defines identity at runtime.
- **Value objects and entity identity** — `ValueObject` marks immutable value-based types. `AbstractValueObject<T>` provides class-sensitive equality for immutable non-record values. `EntityId<T>` and `UuidEntityId<T>` provide strongly typed, UUID-backed entity identity without introducing any entity or persistence abstraction.
- **Domain event contracts** — `DomainEvent`, `AbstractDomainEvent`, and `EventMetadata` describe immutable aggregate event facts. `DomainEventPublisher` is a transport-neutral contract, with `NoOpDomainEventPublisher` for intentionally disabled publication.
- **Aggregate infrastructure** — `AggregateRoot<ID>` owns a strongly typed identity and an internal buffer of uncommitted domain events. `VersionedAggregateRoot<ID>` adds an optimistic `Version` without any persistence, ORM, or framework coupling.
- **Validation helpers** — `Guard` provides fail-fast statement validation, while `Preconditions` returns validated values for expression-oriented code. Both use the platform `ValidationException`; `ValidationError` supports explicit validation-failure data.
- **Time** — `ClockProvider` separates time acquisition from consumers. `SystemClockProvider` uses the system UTC clock in production, while `FixedClockProvider` supplies a deterministic instant for tests.
- **Optimistic versions** — `Version` is a non-negative, immutable `long` value object. Advancing a version uses overflow-safe arithmetic.
- **Exceptions** — `PlatformException` is the common runtime base. `TechnicalException` identifies infrastructure failures, and `ValidationException` identifies invalid technical input or state.
- **Result API** — `Result<T>` represents either `Success<T>` or `Failure<T>`. Failures carry immutable `Problem` values with stable codes, category, severity, details, diagnostic cause, timestamp, and optional trace identifier.

## Design decisions

- The module has no production dependencies, including no Spring, persistence, web, or service framework dependencies.
- Java records are used for identifier and version value objects because their immutability and value-based equality express the intended semantics directly.
- UUID entity identifiers use a phantom generic type to prevent accidental mixing of identifiers in source code. Their runtime equality is defined solely by UUID value, and their canonical text form is the UUID string.
- Records are preferred for self-contained values. `AbstractValueObject<T>` exists for immutable values that need an inheritance-friendly equality template; subclasses must expose only immutable equality components.
- Domain events carry only immutable metadata in platform-core. Kafka, RabbitMQ, Spring events, persistence, retries, and delivery guarantees are adapter concerns for higher-level modules.
- Aggregate event lists are intentionally mutable only inside an aggregate. `domainEvents()` returns an immutable snapshot, registration is protected, and clearing is an explicit outer-boundary lifecycle action. Version increments are protected so persistence adapters do not leak into the aggregate model.
- Validation helpers deliberately depend only on the Java standard library. They are for technical preconditions, not a replacement for service-owned business validation or an external validation framework.
- Time is exposed as `Instant`, avoiding implicit time-zone behavior. The production provider uses UTC; callers that need presentation time zones must handle them outside this module.
- Validation of primitive invariants happens at construction time. `Version` rejects negative values, and identifier/clock inputs reject `null`.
- The exception hierarchy is intentionally shallow. It classifies failures without encoding business semantics.

## Result API guidance

### Why results instead of exceptions

Expected business failures are part of normal control flow: a caller needs to inspect, map, or present them. Representing them as `Failure<T>` makes that obligation visible in the method signature, composes through `map` and `flatMap`, and avoids using stack unwinding as ordinary branching. Exceptions remain appropriate for programmer errors, unrecoverable failures, and explicit boundary escalation through `Result.orElseThrow()`.

### Performance implications

Success and failure results are small immutable value objects. A normal expected failure does not allocate a stack trace or unwind the call stack, unlike a newly created exception. Function-based operations may allocate lambdas, and problem details or causes should be added only when diagnostic value justifies their cost. Do not use `Result` in tight, allocation-sensitive loops without measuring.

### Recommended usage

Return `Result<T>` from operations with expected, caller-actionable outcomes. Use `ProblemCode` for stable machine handling, `message` for human context, and `details` for safe diagnostic facts. Prefer `map` for pure transformations, `flatMap` to compose result-producing operations, `fold` at presentation or boundary layers, and `ifSuccess`/`ifFailure` only for clearly scoped side effects.

### Anti-patterns

- Do not wrap every exception blindly as a `Problem`; classify or rethrow unexpected faults deliberately.
- Do not use `orElseThrow()` in ordinary business flow; doing so discards the explicit failure contract.
- Do not put sensitive values in `Problem.message`, `details`, or a problem exposed outside a trusted boundary.
- Do not use `Result` to represent optional absence; model absence explicitly where it is not a failure.
- Do not mutate or reuse external maps as problem details; `Problem` snapshots details to preserve its immutable contract.

It must remain independent of every other StoneERP platform module.
