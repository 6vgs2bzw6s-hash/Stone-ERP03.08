package com.stoneerp.platform.core.event;

/**
 * Contract for publishing a {@link DomainEvent} beyond the current operation boundary.
 *
 * <p>Implementations in platform-core remain transport-agnostic. Messaging adapters belong in
 * higher-level modules.
 */
public interface DomainEventPublisher {

    /**
     * Publishes an event.
     *
     * @param event the non-null event to publish
     */
    void publish(DomainEvent event);
}
