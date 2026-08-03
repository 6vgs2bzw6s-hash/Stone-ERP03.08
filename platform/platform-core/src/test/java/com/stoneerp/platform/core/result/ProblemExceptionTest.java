package com.stoneerp.platform.core.result;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

class ProblemExceptionTest {

    @Test
    void exposesProblemMessageAndCause() {
        RuntimeException cause = new RuntimeException("cause");
        Problem problem = Problem.builder()
                .code(ProblemCode.of("TECHNICAL"))
                .message("Unavailable")
                .category(ProblemCategory.TECHNICAL)
                .cause(cause)
                .build();

        ProblemException exception = new ProblemException(problem);

        assertEquals("Unavailable", exception.getMessage());
        assertSame(cause, exception.getCause());
        assertSame(problem, exception.problem());
    }
}
