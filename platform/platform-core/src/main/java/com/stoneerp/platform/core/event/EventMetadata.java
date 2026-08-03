package com.stoneerp.platform.core.event;

import com.stoneerp.platform.core.identity.EntityId;
import com.stoneerp.platform.core.version.Version;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/**
 * Immutable technical metadata that identifies and orders a {@link DomainEvent}.
 *
 * @param eventId unique event identifier
 * @param occurredAt instant at which the event occurred
 * @param aggregateId strongly typed aggregate identity
 * @param aggregateType stable aggregate type name
 * @param eventType stable event type name
 * @param version aggregate version associated with the event
 */
public record EventMetadata(
        UUID eventId,
        Instant occurredAt,
        EntityId<?> aggregateId,
        String aggregateType,
        String eventType,
        Version version)
        implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Validates immutable event metadata.
     */
    public EventMetadata {
        Objects.requireNonNull(eventId, "eventId must not be null");
        Objects.requireNonNull(occurredAt, "occurredAt must not be null");
        Objects.requireNonNull(aggregateId, "aggregateId must not be null");
        Objects.requireNonNull(aggregateType, "aggregateType must not be null");
        Objects.requireNonNull(eventType, "eventType must not be null");
        Objects.requireNonNull(version, "version must not be null");
        if (aggregateType.isBlank()) {
            throw new IllegalArgumentException("aggregateType must not be blank");
        }
        if (eventType.isBlank()) {
            throw new IllegalArgumentException("eventType must not be blank");
        }
    }
}
