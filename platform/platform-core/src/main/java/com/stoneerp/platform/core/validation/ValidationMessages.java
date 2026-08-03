package com.stoneerp.platform.core.validation;

/** Centralized default messages for dependency-free validation primitives. */
public final class ValidationMessages {

    /** Default message for a missing required value. */
    public static final String NOT_NULL = "value must not be null";

    /** Default message for a missing or blank text value. */
    public static final String NOT_BLANK = "value must not be blank";

    /** Default message for an empty collection. */
    public static final String NOT_EMPTY = "value must not be empty";

    /** Default message for a value that must be greater than zero. */
    public static final String POSITIVE = "value must be positive";

    /** Default message for a value that must be zero or greater. */
    public static final String NON_NEGATIVE = "value must not be negative";

    /** Default message for an invalid state. */
    public static final String STATE = "state requirement was not met";

    /** Default message for a condition expected to be true. */
    public static final String IS_TRUE = "condition must be true";

    /** Default message for a condition expected to be false. */
    public static final String IS_FALSE = "condition must be false";

    private ValidationMessages() {
    }
}
