package com.stoneerp.platform.core.identifier;

import java.io.Serial;
import java.util.Objects;
import java.util.UUID;

/**
 * An immutable, serializable {@link Identifier} backed by a UUID.
 *
 * @param <T> the identified kind
 */
public record UuidIdentifier<T>(UUID value) implements Identifier<T> {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Creates an identifier and rejects a missing UUID value.
     *
     * @param value the UUID value
     */
    public UuidIdentifier {
        Objects.requireNonNull(value, "value must not be null");
    }

    /**
     * Creates an identifier from an existing UUID.
     *
     * @param value the UUID value
     * @param <T> the identified kind
     * @return a UUID-backed identifier
     */
    public static <T> UuidIdentifier<T> of(UUID value) {
        return new UuidIdentifier<>(value);
    }

    /**
     * Creates an identifier with a randomly generated UUID.
     *
     * @param <T> the identified kind
     * @return a new identifier
     */
    public static <T> UuidIdentifier<T> random() {
        return new UuidIdentifier<>(UUID.randomUUID());
    }

    /**
     * Parses an identifier from the standard UUID textual representation.
     *
     * @param value the UUID text
     * @param <T> the identified kind
     * @return a UUID-backed identifier
     * @throws IllegalArgumentException if {@code value} is not a valid UUID
     */
    public static <T> UuidIdentifier<T> parse(String value) {
        return new UuidIdentifier<>(UUID.fromString(value));
    }
}
