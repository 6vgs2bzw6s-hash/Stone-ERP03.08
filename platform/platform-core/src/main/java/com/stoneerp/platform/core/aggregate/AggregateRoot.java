package com.stoneerp.platform.core.aggregate;

import com.stoneerp.platform.core.event.DomainEvent;
import com.stoneerp.platform.core.identity.EntityId;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Dependency-free base for an aggregate that owns an identity and records uncommitted domain events.
 *
 * <p>The aggregate identifier is immutable. Event registration is intentionally protected so only
 * aggregate behavior can record events. Consumers receive immutable event snapshots and must not
 * mutate aggregate internals.
 *
 * @param <ID> the aggregate identity type
 */
public abstract class AggregateRoot<ID extends EntityId<?>> {

    private final ID id;
    private final List<DomainEvent> domainEvents = new ArrayList<>();

    /**
     * Creates an aggregate with an immutable identity.
     *
     * @param id the non-null aggregate identity
     */
    protected AggregateRoot(ID id) {
        this.id = Objects.requireNonNull(id, "id must not be null");
    }

    /**
     * Returns the aggregate identity.
     *
     * @return the immutable aggregate identity
     */
    public final ID id() {
        return id;
    }

    /**
     * Returns an immutable snapshot of registered, uncommitted domain events.
     *
     * @return an unmodifiable event list
     */
    public final List<DomainEvent> domainEvents() {
        return List.copyOf(domainEvents);
    }

    /**
     * Registers an event produced by aggregate behavior.
     *
     * @param event the non-null event to register
     * @param <E> the concrete event type
     * @return the registered event for fluent aggregate code
     */
    protected final <E extends DomainEvent> E registerEvent(E event) {
        E registeredEvent = Objects.requireNonNull(event, "event must not be null");
        domainEvents.add(registeredEvent);
        return registeredEvent;
    }

    /** Clears all registered domain events after they have been handled by an outer boundary. */
    public final void clearDomainEvents() {
        domainEvents.clear();
    }
}
