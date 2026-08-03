package com.stoneerp.platform.core.validation;

import java.util.Objects;

/** Immutable validation error information suitable for explicit result-based failure handling. */
public record ValidationError(String code, String message) {

    /**
     * Creates a validation error with non-blank code and message.
     *
     * @param code the stable validation error code
     * @param message the human-readable validation error message
     */
    public ValidationError {
        Objects.requireNonNull(code, "code must not be null");
        Objects.requireNonNull(message, "message must not be null");
        if (code.isBlank()) {
            throw new IllegalArgumentException("code must not be blank");
        }
        if (message.isBlank()) {
            throw new IllegalArgumentException("message must not be blank");
        }
    }
}
