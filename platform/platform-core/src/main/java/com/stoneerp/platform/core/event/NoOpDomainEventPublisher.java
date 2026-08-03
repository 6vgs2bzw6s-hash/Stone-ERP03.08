package com.stoneerp.platform.core.event;

import java.util.Objects;

/**
 * Stateless {@link DomainEventPublisher} implementation that intentionally discards valid events.
 *
 * <p>It is suitable for tests and compositions where publication is intentionally disabled.
 */
public final class NoOpDomainEventPublisher implements DomainEventPublisher {

    /**
     * Discards a non-null event.
     *
     * @param event the event to discard
     */
    @Override
    public void publish(DomainEvent event) {
        Objects.requireNonNull(event, "event must not be null");
    }
}
