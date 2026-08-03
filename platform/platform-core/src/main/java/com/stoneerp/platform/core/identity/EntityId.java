package com.stoneerp.platform.core.identity;

import com.stoneerp.platform.core.value.ValueObject;
import java.util.UUID;

/**
 * A strongly typed, immutable identity for an entity type.
 *
 * <p>The type parameter is a compile-time marker for the entity kind. UUID value equality defines
 * identity at runtime.
 *
 * @param <T> the identified entity type
 */
public interface EntityId<T> extends ValueObject {

    /**
     * Returns the immutable UUID value.
     *
     * @return the UUID identity value
     */
    UUID value();

    /**
     * Creates an entity identifier from a UUID.
     *
     * @param value the non-null UUID value
     * @param <T> the identified entity type
     * @return a UUID entity identifier
     */
    static <T> UuidEntityId<T> of(UUID value) {
        return UuidEntityId.of(value);
    }

    /**
     * Creates an entity identifier with a random UUID.
     *
     * @param <T> the identified entity type
     * @return a new UUID entity identifier
     */
    static <T> UuidEntityId<T> random() {
        return UuidEntityId.random();
    }

    /**
     * Parses an entity identifier from UUID text.
     *
     * @param value the UUID text
     * @param <T> the identified entity type
     * @return a UUID entity identifier
     * @throws IllegalArgumentException if the text is not a valid UUID
     */
    static <T> UuidEntityId<T> parse(String value) {
        return UuidEntityId.parse(value);
    }
}
