package com.stoneerp.platform.core.exception;

import java.io.Serial;

/** Identifies invalid technical input or state detected by platform infrastructure. */
public final class ValidationException extends PlatformException {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Creates an exception with a detail message.
     *
     * @param message the detail message
     */
    public ValidationException(String message) {
        super(message);
    }

    /**
     * Creates an exception with a detail message and cause.
     *
     * @param message the detail message
     * @param cause the underlying cause
     */
    public ValidationException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Creates an exception with a cause.
     *
     * @param cause the underlying cause
     */
    public ValidationException(Throwable cause) {
        super(cause);
    }
}
