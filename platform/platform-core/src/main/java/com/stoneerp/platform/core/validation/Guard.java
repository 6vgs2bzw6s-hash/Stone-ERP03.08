package com.stoneerp.platform.core.validation;

import com.stoneerp.platform.core.exception.ValidationException;
import java.util.Collection;

/**
 * Fail-fast validation helpers that throw {@link ValidationException} when a precondition fails.
 *
 * <p>Use this API for statement-oriented validation. Use {@link Preconditions} when the validated
 * value should be returned for direct assignment or expression composition.
 */
public final class Guard {

    private Guard() {
    }

    /**
     * Requires a non-null value.
     *
     * @param value the value to validate
     * @param message the failure message
     * @throws ValidationException if the value is null
     */
    public static void notNull(Object value, String message) {
        if (value == null) {
            throw validationFailure(message);
        }
    }

    /**
     * Requires non-null, non-blank text.
     *
     * @param value the text to validate
     * @param message the failure message
     * @throws ValidationException if the text is null or blank
     */
    public static void notBlank(String value, String message) {
        if (value == null || value.isBlank()) {
            throw validationFailure(message);
        }
    }

    /**
     * Requires a non-null, non-empty collection.
     *
     * @param value the collection to validate
     * @param message the failure message
     * @throws ValidationException if the collection is null or empty
     */
    public static void notEmpty(Collection<?> value, String message) {
        if (value == null || value.isEmpty()) {
            throw validationFailure(message);
        }
    }

    /**
     * Requires a positive numeric value.
     *
     * @param value the number to validate
     * @param message the failure message
     * @throws ValidationException if the value is zero or negative
     */
    public static void positive(long value, String message) {
        if (value <= 0) {
            throw validationFailure(message);
        }
    }

    /**
     * Requires a non-negative numeric value.
     *
     * @param value the number to validate
     * @param message the failure message
     * @throws ValidationException if the value is negative
     */
    public static void nonNegative(long value, String message) {
        if (value < 0) {
            throw validationFailure(message);
        }
    }

    /**
     * Requires a valid state condition.
     *
     * @param condition the state condition
     * @param message the failure message
     * @throws ValidationException if the condition is false
     */
    public static void state(boolean condition, String message) {
        if (!condition) {
            throw validationFailure(message);
        }
    }

    /**
     * Requires a condition to be true.
     *
     * @param condition the condition
     * @param message the failure message
     * @throws ValidationException if the condition is false
     */
    public static void isTrue(boolean condition, String message) {
        state(condition, message);
    }

    /**
     * Requires a condition to be false.
     *
     * @param condition the condition
     * @param message the failure message
     * @throws ValidationException if the condition is true
     */
    public static void isFalse(boolean condition, String message) {
        if (condition) {
            throw validationFailure(message);
        }
    }

    private static ValidationException validationFailure(String message) {
        return new ValidationException(message);
    }
}
