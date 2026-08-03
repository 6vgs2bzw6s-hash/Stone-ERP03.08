package com.stoneerp.platform.core.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

class TechnicalExceptionTest {

    @Test
    void isPlatformExceptionAndRetainsMessage() {
        TechnicalException exception = new TechnicalException("failure");

        assertInstanceOf(PlatformException.class, exception);
        assertEquals("failure", exception.getMessage());
    }

    @Test
    void retainsMessageAndCause() {
        RuntimeException cause = new RuntimeException("cause");
        TechnicalException exception = new TechnicalException("failure", cause);

        assertEquals("failure", exception.getMessage());
        assertSame(cause, exception.getCause());
    }

    @Test
    void retainsCause() {
        RuntimeException cause = new RuntimeException("cause");

        assertSame(cause, new TechnicalException(cause).getCause());
    }
}
