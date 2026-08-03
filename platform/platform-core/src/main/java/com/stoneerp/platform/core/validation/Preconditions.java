package com.stoneerp.platform.core.validation;

import java.util.Collection;

/**
 * Value-returning validation helpers for concise precondition checks.
 *
 * <p>All failures throw the existing platform {@code ValidationException} through {@link Guard}.
 */
public final class Preconditions {

    private Preconditions() {
    }

    /**
     * Returns a validated non-null value.
     *
     * @param value the value to validate
     * @param <T> the value type
     * @return the original non-null value
     */
    public static <T> T notNull(T value) {
        Guard.notNull(value, ValidationMessages.NOT_NULL);
        return value;
    }

    /**
     * Returns validated non-blank text.
     *
     * @param value the text to validate
     * @return the original non-blank text
     */
    public static String notBlank(String value) {
        Guard.notBlank(value, ValidationMessages.NOT_BLANK);
        return value;
    }

    /**
     * Returns a validated non-empty collection.
     *
     * @param value the collection to validate
     * @param <T> the collection type
     * @return the original non-empty collection
     */
    public static <T extends Collection<?>> T notEmpty(T value) {
        Guard.notEmpty(value, ValidationMessages.NOT_EMPTY);
        return value;
    }

    /**
     * Returns a validated positive value.
     *
     * @param value the number to validate
     * @return the original positive value
     */
    public static long positive(long value) {
        Guard.positive(value, ValidationMessages.POSITIVE);
        return value;
    }

    /**
     * Returns a validated non-negative value.
     *
     * @param value the number to validate
     * @return the original non-negative value
     */
    public static long nonNegative(long value) {
        Guard.nonNegative(value, ValidationMessages.NON_NEGATIVE);
        return value;
    }

    /**
     * Returns {@code true} after validating a state condition.
     *
     * @param condition the state condition
     * @return {@code true}
     */
    public static boolean state(boolean condition) {
        Guard.state(condition, ValidationMessages.STATE);
        return true;
    }

    /**
     * Returns {@code true} after validating that a condition is true.
     *
     * @param condition the condition
     * @return {@code true}
     */
    public static boolean isTrue(boolean condition) {
        Guard.isTrue(condition, ValidationMessages.IS_TRUE);
        return true;
    }

    /**
     * Returns {@code false} after validating that a condition is false.
     *
     * @param condition the condition
     * @return {@code false}
     */
    public static boolean isFalse(boolean condition) {
        Guard.isFalse(condition, ValidationMessages.IS_FALSE);
        return false;
    }
}
