package com.stoneerp.platform.core.aggregate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.stoneerp.platform.core.event.DomainEvent;
import com.stoneerp.platform.core.event.EventMetadata;
import com.stoneerp.platform.core.identity.UuidEntityId;
import com.stoneerp.platform.core.version.Version;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class AggregateRootTest {

    @Test
    void storesAggregateIdentityAndRegistersEvents() {
        UuidEntityId<Object> id = UuidEntityId.random();
        TestAggregate aggregate = new TestAggregate(id);
        DomainEvent event = event(id);

        assertSame(id, aggregate.id());
        assertSame(event, aggregate.record(event));
        assertEquals(List.of(event), aggregate.domainEvents());
    }

    @Test
    void returnsImmutableEventSnapshot() {
        TestAggregate aggregate = new TestAggregate(UuidEntityId.random());

        List<DomainEvent> events = aggregate.domainEvents();

        assertThrows(UnsupportedOperationException.class, events::clear);
    }

    @Test
    void clearsRegisteredEvents() {
        UuidEntityId<Object> id = UuidEntityId.random();
        TestAggregate aggregate = new TestAggregate(id);
        aggregate.record(event(id));

        aggregate.clearDomainEvents();

        assertEquals(List.of(), aggregate.domainEvents());
    }

    @Test
    void rejectsNullAggregateIdAndEvent() {
        assertThrows(NullPointerException.class, () -> new TestAggregate(null));
        TestAggregate aggregate = new TestAggregate(UuidEntityId.random());
        assertThrows(NullPointerException.class, () -> aggregate.record(null));
    }

    private static DomainEvent event(UuidEntityId<Object> aggregateId) {
        return new TestEvent(new EventMetadata(
                UUID.randomUUID(),
                Instant.EPOCH,
                aggregateId,
                "TestAggregate",
                "TestEvent",
                Version.initial()));
    }

    private static final class TestAggregate extends AggregateRoot<UuidEntityId<Object>> {

        private TestAggregate(UuidEntityId<Object> id) {
            super(id);
        }

        private DomainEvent record(DomainEvent event) {
            return registerEvent(event);
        }
    }

    private record TestEvent(EventMetadata metadata) implements DomainEvent {
    }
}
