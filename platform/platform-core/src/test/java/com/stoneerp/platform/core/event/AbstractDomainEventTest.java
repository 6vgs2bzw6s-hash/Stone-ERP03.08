package com.stoneerp.platform.core.event;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.stoneerp.platform.core.identity.UuidEntityId;
import com.stoneerp.platform.core.version.Version;
import java.time.Instant;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class AbstractDomainEventTest {

    @Test
    void exposesImmutableMetadata() {
        EventMetadata metadata = metadata();
        DomainEvent event = new TestDomainEvent(metadata);

        assertEquals(metadata, event.metadata());
    }

    @Test
    void rejectsNullMetadata() {
        assertThrows(NullPointerException.class, () -> new TestDomainEvent(null));
    }

    private static EventMetadata metadata() {
        return new EventMetadata(
                UUID.randomUUID(),
                Instant.EPOCH,
                UuidEntityId.random(),
                "TestAggregate",
                "TestOccurred",
                Version.initial());
    }

    private static final class TestDomainEvent extends AbstractDomainEvent {

        private TestDomainEvent(EventMetadata metadata) {
            super(metadata);
        }
    }
}
