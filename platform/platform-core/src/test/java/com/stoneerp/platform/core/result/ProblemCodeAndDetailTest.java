package com.stoneerp.platform.core.result;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ProblemCodeAndDetailTest {

    @Test
    void createsProblemCode() {
        assertEquals(new ProblemCode("CODE"), ProblemCode.of("CODE"));
    }

    @Test
    void rejectsBlankProblemCode() {
        assertThrows(IllegalArgumentException.class, () -> new ProblemCode(" "));
    }

    @Test
    void createsProblemDetailAndRejectsBlankParts() {
        assertEquals("field", new ProblemDetail("field", "Invalid").key());
        assertThrows(IllegalArgumentException.class, () -> new ProblemDetail(" ", "Invalid"));
        assertThrows(IllegalArgumentException.class, () -> new ProblemDetail("field", " "));
    }

    @Test
    void exposesProblemCategoryAndSeverityValues() {
        assertEquals(ProblemCategory.VALIDATION, ProblemCategory.valueOf("VALIDATION"));
        assertEquals(ProblemSeverity.ERROR, ProblemSeverity.valueOf("ERROR"));
    }
}
