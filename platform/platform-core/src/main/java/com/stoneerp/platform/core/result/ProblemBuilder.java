package com.stoneerp.platform.core.result;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * An immutable fluent builder for {@link Problem} values.
 *
 * <p>Each mutator returns a new builder, allowing builders to be safely reused and shared without
 * mutation.
 */
public final class ProblemBuilder {

    private final ProblemCode code;
    private final String message;
    private final ProblemCategory category;
    private final ProblemSeverity severity;
    private final Map<String, ProblemDetail> details;
    private final Optional<Throwable> cause;
    private final Instant timestamp;
    private final Optional<String> traceId;

    private ProblemBuilder(
            ProblemCode code,
            String message,
            ProblemCategory category,
            ProblemSeverity severity,
            Map<String, ProblemDetail> details,
            Optional<Throwable> cause,
            Instant timestamp,
            Optional<String> traceId) {
        this.code = code;
        this.message = message;
        this.category = category;
        this.severity = severity;
        this.details = Map.copyOf(details);
        this.cause = cause;
        this.timestamp = timestamp;
        this.traceId = traceId;
    }

    /**
     * Creates a builder with error severity and the current timestamp.
     *
     * @return a new problem builder
     */
    public static ProblemBuilder create() {
        return new ProblemBuilder(
                null,
                null,
                null,
                ProblemSeverity.ERROR,
                Map.of(),
                Optional.empty(),
                Instant.now(),
                Optional.empty());
    }

    /**
     * Sets the stable problem code.
     *
     * @param code the problem code
     * @return a new builder
     */
    public ProblemBuilder code(ProblemCode code) {
        return copy(Objects.requireNonNull(code, "code must not be null"), message, category, severity, details, cause, timestamp, traceId);
    }

    /**
     * Sets the human-readable problem message.
     *
     * @param message the message
     * @return a new builder
     */
    public ProblemBuilder message(String message) {
        return copy(code, Objects.requireNonNull(message, "message must not be null"), category, severity, details, cause, timestamp, traceId);
    }

    /**
     * Sets the problem category.
     *
     * @param category the category
     * @return a new builder
     */
    public ProblemBuilder category(ProblemCategory category) {
        return copy(code, message, Objects.requireNonNull(category, "category must not be null"), severity, details, cause, timestamp, traceId);
    }

    /**
     * Sets the problem severity.
     *
     * @param severity the severity
     * @return a new builder
     */
    public ProblemBuilder severity(ProblemSeverity severity) {
        return copy(code, message, category, Objects.requireNonNull(severity, "severity must not be null"), details, cause, timestamp, traceId);
    }

    /**
     * Adds or replaces a detail by its key.
     *
     * @param detail the detail to add
     * @return a new builder
     */
    public ProblemBuilder detail(ProblemDetail detail) {
        Objects.requireNonNull(detail, "detail must not be null");
        Map<String, ProblemDetail> updatedDetails = new LinkedHashMap<>(details);
        updatedDetails.put(detail.key(), detail);
        return copy(code, message, category, severity, updatedDetails, cause, timestamp, traceId);
    }

    /**
     * Sets a diagnostic cause.
     *
     * @param cause the diagnostic cause
     * @return a new builder
     */
    public ProblemBuilder cause(Throwable cause) {
        return copy(code, message, category, severity, details, Optional.of(Objects.requireNonNull(cause, "cause must not be null")), timestamp, traceId);
    }

    /**
     * Sets the problem creation time.
     *
     * @param timestamp the creation time
     * @return a new builder
     */
    public ProblemBuilder timestamp(Instant timestamp) {
        return copy(code, message, category, severity, details, cause, Objects.requireNonNull(timestamp, "timestamp must not be null"), traceId);
    }

    /**
     * Sets an optional trace identifier.
     *
     * @param traceId the non-blank trace identifier
     * @return a new builder
     */
    public ProblemBuilder traceId(String traceId) {
        Objects.requireNonNull(traceId, "traceId must not be null");
        if (traceId.isBlank()) {
            throw new IllegalArgumentException("traceId must not be blank");
        }
        return copy(code, message, category, severity, details, cause, timestamp, Optional.of(traceId));
    }

    /**
     * Creates the immutable problem value.
     *
     * @return the built problem
     * @throws IllegalStateException if a required property is absent
     */
    public Problem build() {
        if (code == null || message == null || category == null) {
            throw new IllegalStateException("code, message, and category are required");
        }
        return new Problem(code, message, category, severity, details, cause, timestamp, traceId);
    }

    private ProblemBuilder copy(
            ProblemCode newCode,
            String newMessage,
            ProblemCategory newCategory,
            ProblemSeverity newSeverity,
            Map<String, ProblemDetail> newDetails,
            Optional<Throwable> newCause,
            Instant newTimestamp,
            Optional<String> newTraceId) {
        return new ProblemBuilder(newCode, newMessage, newCategory, newSeverity, newDetails, newCause, newTimestamp, newTraceId);
    }
}
