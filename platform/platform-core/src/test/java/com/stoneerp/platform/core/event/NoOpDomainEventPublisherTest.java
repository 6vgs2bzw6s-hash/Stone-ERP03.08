package com.stoneerp.platform.core.event;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.stoneerp.platform.core.identity.UuidEntityId;
import com.stoneerp.platform.core.version.Version;
import java.time.Instant;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class NoOpDomainEventPublisherTest {

    @Test
    void discardsValidEvents() {
        NoOpDomainEventPublisher publisher = new NoOpDomainEventPublisher();
        DomainEvent event = new TestDomainEvent();

        assertDoesNotThrow(() -> publisher.publish(event));
    }

    @Test
    void rejectsNullEvent() {
        NoOpDomainEventPublisher publisher = new NoOpDomainEventPublisher();

        assertThrows(NullPointerException.class, () -> publisher.publish(null));
    }

    private static final class TestDomainEvent extends AbstractDomainEvent {

        private TestDomainEvent() {
            super(new EventMetadata(
                    UUID.randomUUID(),
                    Instant.EPOCH,
                    UuidEntityId.random(),
                    "TestAggregate",
                    "TestOccurred",
                    Version.initial()));
        }
    }
}
