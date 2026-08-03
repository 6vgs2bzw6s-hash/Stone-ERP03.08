package com.stoneerp.platform.core.exception;

import java.io.Serial;

/** Identifies a non-business technical failure in platform infrastructure or integration code. */
public final class TechnicalException extends PlatformException {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Creates an exception with a detail message.
     *
     * @param message the detail message
     */
    public TechnicalException(String message) {
        super(message);
    }

    /**
     * Creates an exception with a detail message and cause.
     *
     * @param message the detail message
     * @param cause the underlying cause
     */
    public TechnicalException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Creates an exception with a cause.
     *
     * @param cause the underlying cause
     */
    public TechnicalException(Throwable cause) {
        super(cause);
    }
}
