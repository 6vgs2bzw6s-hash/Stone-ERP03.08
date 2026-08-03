package com.stoneerp.platform.core.result;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class ProblemTest {

    @Test
    void buildsCompleteImmutableProblem() {
        RuntimeException cause = new RuntimeException("cause");
        Instant timestamp = Instant.parse("2026-08-03T12:00:00Z");
        Problem problem = Problem.builder()
                .code(ProblemCode.of("ORDER.INVALID"))
                .message("Order is invalid")
                .category(ProblemCategory.BUSINESS)
                .severity(ProblemSeverity.WARNING)
                .detail(new ProblemDetail("quantity", "must be positive"))
                .cause(cause)
                .timestamp(timestamp)
                .traceId("trace-1")
                .build();

        assertEquals(ProblemCode.of("ORDER.INVALID"), problem.code());
        assertEquals("Order is invalid", problem.message());
        assertEquals(ProblemCategory.BUSINESS, problem.category());
        assertEquals(ProblemSeverity.WARNING, problem.severity());
        assertEquals(new ProblemDetail("quantity", "must be positive"), problem.details().get("quantity"));
        assertEquals(Optional.of(cause), problem.cause());
        assertEquals(timestamp, problem.timestamp());
        assertEquals(Optional.of("trace-1"), problem.traceId());
        assertThrows(UnsupportedOperationException.class, () -> problem.details().put("other", new ProblemDetail("other", "other")));
    }

    @Test
    void copiesDirectlySuppliedDetails() {
        Map<String, ProblemDetail> details = new LinkedHashMap<>();
        details.put("name", new ProblemDetail("name", "is required"));
        Problem problem = new Problem(
                ProblemCode.of("INVALID"),
                "Invalid",
                ProblemCategory.VALIDATION,
                ProblemSeverity.ERROR,
                details,
                Optional.empty(),
                Instant.EPOCH,
                Optional.empty());

        details.clear();

        assertFalse(problem.details().isEmpty());
    }

    @Test
    void rejectsInvalidProblemFields() {
        assertThrows(IllegalArgumentException.class, () -> new Problem(
                ProblemCode.of("INVALID"),
                " ",
                ProblemCategory.VALIDATION,
                ProblemSeverity.ERROR,
                Map.of(),
                Optional.empty(),
                Instant.EPOCH,
                Optional.empty()));
    }

    @Test
    void createsBuilderWithDefaults() {
        Problem problem = Problem.builder()
                .code(ProblemCode.of("DEFAULT"))
                .message("Default severity")
                .category(ProblemCategory.TECHNICAL)
                .build();

        assertEquals(ProblemSeverity.ERROR, problem.severity());
        assertNotNull(problem.timestamp());
        assertTrueEmpty(problem.cause());
        assertTrueEmpty(problem.traceId());
    }

    private static void assertTrueEmpty(Optional<?> optional) {
        assertFalse(optional.isPresent());
    }
}
