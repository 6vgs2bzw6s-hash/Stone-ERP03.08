package com.stoneerp.platform.core.event;

import java.io.Serial;
import java.util.Objects;

/**
 * Immutable base implementation of {@link DomainEvent} that stores validated event metadata.
 *
 * <p>Concrete events must add only immutable payload state and must not override {@link #metadata()}.
 */
public abstract class AbstractDomainEvent implements DomainEvent {

    @Serial
    private static final long serialVersionUID = 1L;

    private final EventMetadata metadata;

    /**
     * Creates an event with immutable metadata.
     *
     * @param metadata the non-null event metadata
     */
    protected AbstractDomainEvent(EventMetadata metadata) {
        this.metadata = Objects.requireNonNull(metadata, "metadata must not be null");
    }

    /** {@inheritDoc} */
    @Override
    public final EventMetadata metadata() {
        return metadata;
    }
}
