package com.stoneerp.platform.core.result;

import java.util.Objects;

/** A stable, machine-readable identifier for a {@link Problem}. */
public record ProblemCode(String value) {

    /**
     * Creates a problem code.
     *
     * @param value the non-blank code value
     * @throws IllegalArgumentException if the value is blank
     */
    public ProblemCode {
        Objects.requireNonNull(value, "value must not be null");
        if (value.isBlank()) {
            throw new IllegalArgumentException("value must not be blank");
        }
    }

    /**
     * Creates a problem code from text.
     *
     * @param value the non-blank code value
     * @return the problem code
     */
    public static ProblemCode of(String value) {
        return new ProblemCode(value);
    }
}
