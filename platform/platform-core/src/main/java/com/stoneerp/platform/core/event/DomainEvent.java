package com.stoneerp.platform.core.event;

import java.io.Serializable;

/**
 * Immutable contract for a fact that occurred in a domain aggregate.
 *
 * <p>This contract describes an event only. Publication, transport, persistence, and delivery
 * guarantees are intentionally outside platform-core.
 */
public interface DomainEvent extends Serializable {

    /**
     * Returns the immutable metadata describing this event.
     *
     * @return the event metadata
     */
    EventMetadata metadata();
}
