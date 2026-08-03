package com.stoneerp.platform.core.version;

import java.io.Serial;
import java.io.Serializable;

/**
 * An immutable, non-negative optimistic-lock version value.
 *
 * <p>Version values are technical concurrency tokens and do not encode domain lifecycle state.
 */
public record Version(long value) implements Comparable<Version>, Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Creates a version value.
     *
     * @param value the non-negative version value
     * @throws IllegalArgumentException if {@code value} is negative
     */
    public Version {
        if (value < 0) {
            throw new IllegalArgumentException("value must not be negative");
        }
    }

    /**
     * Returns the initial version value.
     *
     * @return version zero
     */
    public static Version initial() {
        return new Version(0);
    }

    /**
     * Returns the next version using overflow-safe arithmetic.
     *
     * @return the incremented version
     * @throws ArithmeticException if the version cannot be incremented
     */
    public Version next() {
        return new Version(Math.addExact(value, 1));
    }

    /**
     * Compares this version with another version by numeric value.
     *
     * @param other the version to compare
     * @return a negative integer, zero, or a positive integer as this version is less than, equal to,
     *     or greater than {@code other}
     */
    @Override
    public int compareTo(Version other) {
        return Long.compare(value, other.value);
    }
}
