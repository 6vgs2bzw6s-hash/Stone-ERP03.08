package com.stoneerp.platform.core.validation;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.stoneerp.platform.core.exception.ValidationException;
import java.util.List;
import org.junit.jupiter.api.Test;

class GuardTest {

    @Test
    void validatesNotNull() {
        assertDoesNotThrow(() -> Guard.notNull("value", "required"));
        assertFailure("required", () -> Guard.notNull(null, "required"));
    }

    @Test
    void validatesNotBlank() {
        assertDoesNotThrow(() -> Guard.notBlank("value", "required"));
        assertFailure("required", () -> Guard.notBlank(" ", "required"));
    }

    @Test
    void validatesNotEmpty() {
        assertDoesNotThrow(() -> Guard.notEmpty(List.of("value"), "required"));
        assertFailure("required", () -> Guard.notEmpty(List.of(), "required"));
    }

    @Test
    void validatesPositive() {
        assertDoesNotThrow(() -> Guard.positive(1, "positive"));
        assertFailure("positive", () -> Guard.positive(0, "positive"));
    }

    @Test
    void validatesNonNegative() {
        assertDoesNotThrow(() -> Guard.nonNegative(0, "non-negative"));
        assertFailure("non-negative", () -> Guard.nonNegative(-1, "non-negative"));
    }

    @Test
    void validatesState() {
        assertDoesNotThrow(() -> Guard.state(true, "state"));
        assertFailure("state", () -> Guard.state(false, "state"));
    }

    @Test
    void validatesTrueCondition() {
        assertDoesNotThrow(() -> Guard.isTrue(true, "true"));
        assertFailure("true", () -> Guard.isTrue(false, "true"));
    }

    @Test
    void validatesFalseCondition() {
        assertDoesNotThrow(() -> Guard.isFalse(false, "false"));
        assertFailure("false", () -> Guard.isFalse(true, "false"));
    }

    private static void assertFailure(String message, Runnable action) {
        ValidationException exception = assertThrows(ValidationException.class, action::run);
        assertEquals(message, exception.getMessage());
    }
}
