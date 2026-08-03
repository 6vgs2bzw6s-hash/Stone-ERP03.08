package com.stoneerp.platform.core.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

class PlatformExceptionTest {

    @Test
    void retainsMessage() {
        PlatformException exception = new PlatformException("failure");

        assertEquals("failure", exception.getMessage());
    }

    @Test
    void retainsMessageAndCause() {
        RuntimeException cause = new RuntimeException("cause");
        PlatformException exception = new PlatformException("failure", cause);

        assertEquals("failure", exception.getMessage());
        assertSame(cause, exception.getCause());
    }

    @Test
    void retainsCause() {
        RuntimeException cause = new RuntimeException("cause");

        assertSame(cause, new PlatformException(cause).getCause());
    }
}
