package com.stoneerp.platform.core.identity;

import java.io.Serial;
import java.util.Objects;
import java.util.UUID;

/**
 * An immutable, serializable {@link EntityId} backed by a UUID.
 *
 * @param <T> the identified entity type
 */
public record UuidEntityId<T>(UUID value) implements EntityId<T> {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Creates a UUID entity identifier.
     *
     * @param value the non-null UUID value
     */
    public UuidEntityId {
        Objects.requireNonNull(value, "value must not be null");
    }

    /**
     * Creates an entity identifier from a UUID.
     *
     * @param value the non-null UUID value
     * @param <T> the identified entity type
     * @return a UUID entity identifier
     */
    public static <T> UuidEntityId<T> of(UUID value) {
        return new UuidEntityId<>(value);
    }

    /**
     * Creates an entity identifier with a random UUID.
     *
     * @param <T> the identified entity type
     * @return a new UUID entity identifier
     */
    public static <T> UuidEntityId<T> random() {
        return new UuidEntityId<>(UUID.randomUUID());
    }

    /**
     * Parses an entity identifier from UUID text.
     *
     * @param value the UUID text
     * @param <T> the identified entity type
     * @return a UUID entity identifier
     * @throws IllegalArgumentException if the text is not a valid UUID
     */
    public static <T> UuidEntityId<T> parse(String value) {
        return new UuidEntityId<>(UUID.fromString(value));
    }

    /**
     * Returns the canonical UUID text.
     *
     * @return the UUID value as text
     */
    @Override
    public String toString() {
        return value.toString();
    }
}
