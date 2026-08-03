package com.stoneerp.platform.core.validation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ValidationErrorTest {

    @Test
    void createsImmutableValidationError() {
        ValidationError error = new ValidationError("NAME_REQUIRED", "Name is required");

        assertEquals("NAME_REQUIRED", error.code());
        assertEquals("Name is required", error.message());
    }

    @Test
    void rejectsBlankCodeAndMessage() {
        assertThrows(IllegalArgumentException.class, () -> new ValidationError(" ", "Message"));
        assertThrows(IllegalArgumentException.class, () -> new ValidationError("CODE", " "));
    }
}
