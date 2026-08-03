package com.stoneerp.platform.core.identifier;

import java.io.Serializable;
import java.util.UUID;

/**
 * A typed, immutable identifier whose runtime value is a UUID.
 *
 * <p>The type parameter is a compile-time marker for the identified kind. It does not take part in
 * runtime equality; two UUID-backed identifiers are equal when their UUID values are equal.
 *
 * @param <T> the identified kind
 */
public interface Identifier<T> extends Serializable {

    /**
     * Returns the UUID value of this identifier.
     *
     * @return the immutable UUID value
     */
    UUID value();

    /**
     * Creates an identifier from an existing UUID.
     *
     * @param value the UUID value
     * @param <T> the identified kind
     * @return a UUID-backed identifier
     */
    static <T> UuidIdentifier<T> of(UUID value) {
        return new UuidIdentifier<>(value);
    }

    /**
     * Parses an identifier from the standard UUID textual representation.
     *
     * @param value the UUID text
     * @param <T> the identified kind
     * @return a UUID-backed identifier
     * @throws IllegalArgumentException if {@code value} is not a valid UUID
     */
    static <T> UuidIdentifier<T> parse(String value) {
        return UuidIdentifier.parse(value);
    }
}
