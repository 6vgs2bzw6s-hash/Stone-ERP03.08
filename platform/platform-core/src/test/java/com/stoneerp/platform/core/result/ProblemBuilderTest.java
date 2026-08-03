package com.stoneerp.platform.core.result;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.Instant;
import org.junit.jupiter.api.Test;

class ProblemBuilderTest {

    @Test
    void builderMethodsReturnNewInstances() {
        ProblemBuilder original = ProblemBuilder.create();
        ProblemBuilder changed = original.code(ProblemCode.of("CODE"));

        assertThrows(IllegalStateException.class, original::build);
        assertThrows(IllegalStateException.class, changed::build);
    }

    @Test
    void replacesDetailWithSameKey() {
        Problem problem = completeBuilder()
                .detail(new ProblemDetail("field", "first"))
                .detail(new ProblemDetail("field", "second"))
                .build();

        assertEquals(new ProblemDetail("field", "second"), problem.details().get("field"));
    }

    @Test
    void rejectsBlankTraceIdAndMissingRequiredFields() {
        assertThrows(IllegalArgumentException.class, () -> ProblemBuilder.create().traceId(" "));
        assertThrows(IllegalStateException.class, ProblemBuilder.create()::build);
    }

    @Test
    void supportsConfiguredTimestampAndSeverity() {
        Instant timestamp = Instant.parse("2026-08-03T12:00:00Z");
        Problem problem = completeBuilder().severity(ProblemSeverity.CRITICAL).timestamp(timestamp).build();

        assertEquals(ProblemSeverity.CRITICAL, problem.severity());
        assertEquals(timestamp, problem.timestamp());
    }

    private static ProblemBuilder completeBuilder() {
        return ProblemBuilder.create()
                .code(ProblemCode.of("CODE"))
                .message("Message")
                .category(ProblemCategory.TECHNICAL);
    }
}
