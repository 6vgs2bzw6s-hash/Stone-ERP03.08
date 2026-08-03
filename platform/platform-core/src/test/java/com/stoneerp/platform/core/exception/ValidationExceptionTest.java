package com.stoneerp.platform.core.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

class ValidationExceptionTest {

    @Test
    void isPlatformExceptionAndRetainsMessage() {
        ValidationException exception = new ValidationException("invalid");

        assertInstanceOf(PlatformException.class, exception);
        assertEquals("invalid", exception.getMessage());
    }

    @Test
    void retainsMessageAndCause() {
        RuntimeException cause = new RuntimeException("cause");
        ValidationException exception = new ValidationException("invalid", cause);

        assertEquals("invalid", exception.getMessage());
        assertSame(cause, exception.getCause());
    }

    @Test
    void retainsCause() {
        RuntimeException cause = new RuntimeException("cause");

        assertSame(cause, new ValidationException(cause).getCause());
    }
}
