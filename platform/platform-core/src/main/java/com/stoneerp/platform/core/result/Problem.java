package com.stoneerp.platform.core.result;

import java.time.Instant;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * An immutable description of an expected operation failure or an explicitly represented technical
 * failure.
 *
 * <p>Problem values are safe to carry through pure Java layers. The optional cause is retained for
 * diagnostics and must not be exposed to untrusted callers without an explicit policy.
 *
 * @param code the stable machine-readable code
 * @param message the human-readable summary
 * @param category the broad problem classification
 * @param severity the operational severity
 * @param details immutable keyed details
 * @param cause an optional diagnostic cause
 * @param timestamp the time the problem was created
 * @param traceId an optional correlation identifier
 */
public record Problem(
        ProblemCode code,
        String message,
        ProblemCategory category,
        ProblemSeverity severity,
        Map<String, ProblemDetail> details,
        Optional<Throwable> cause,
        Instant timestamp,
        Optional<String> traceId) {

    /**
     * Validates required fields and takes an immutable snapshot of details.
     */
    public Problem {
        Objects.requireNonNull(code, "code must not be null");
        Objects.requireNonNull(message, "message must not be null");
        Objects.requireNonNull(category, "category must not be null");
        Objects.requireNonNull(severity, "severity must not be null");
        Objects.requireNonNull(details, "details must not be null");
        Objects.requireNonNull(cause, "cause must not be null");
        Objects.requireNonNull(timestamp, "timestamp must not be null");
        Objects.requireNonNull(traceId, "traceId must not be null");
        if (message.isBlank()) {
            throw new IllegalArgumentException("message must not be blank");
        }
        details = Map.copyOf(details);
    }

    /**
     * Starts construction of a problem value.
     *
     * @return an immutable problem builder
     */
    public static ProblemBuilder builder() {
        return ProblemBuilder.create();
    }
}
