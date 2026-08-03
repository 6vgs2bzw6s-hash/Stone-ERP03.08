package com.stoneerp.platform.core.result;

import java.util.Objects;

/** An immutable, human-readable detail associated with a {@link Problem}. */
public record ProblemDetail(String key, String message) {

    /**
     * Creates a problem detail.
     *
     * @param key the non-blank detail key
     * @param message the non-blank detail message
     */
    public ProblemDetail {
        Objects.requireNonNull(key, "key must not be null");
        Objects.requireNonNull(message, "message must not be null");
        if (key.isBlank()) {
            throw new IllegalArgumentException("key must not be blank");
        }
        if (message.isBlank()) {
            throw new IllegalArgumentException("message must not be blank");
        }
    }
}
