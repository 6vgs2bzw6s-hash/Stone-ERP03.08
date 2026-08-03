package com.stoneerp.platform.core.event;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.stoneerp.platform.core.identity.UuidEntityId;
import com.stoneerp.platform.core.version.Version;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.Instant;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class EventMetadataTest {

    @Test
    void createsImmutableMetadata() {
        EventMetadata metadata = metadata();

        assertEquals("Order", metadata.aggregateType());
        assertEquals("OrderPlaced", metadata.eventType());
        assertEquals(new Version(2), metadata.version());
    }

    @Test
    void rejectsMissingAndBlankRequiredValues() {
        EventMetadata metadata = metadata();

        assertThrows(NullPointerException.class, () -> new EventMetadata(
                null,
                metadata.occurredAt(),
                metadata.aggregateId(),
                metadata.aggregateType(),
                metadata.eventType(),
                metadata.version()));
        assertThrows(IllegalArgumentException.class, () -> new EventMetadata(
                metadata.eventId(),
                metadata.occurredAt(),
                metadata.aggregateId(),
                " ",
                metadata.eventType(),
                metadata.version()));
        assertThrows(IllegalArgumentException.class, () -> new EventMetadata(
                metadata.eventId(),
                metadata.occurredAt(),
                metadata.aggregateId(),
                metadata.aggregateType(),
                " ",
                metadata.version()));
    }

    @Test
    void supportsJavaSerialization() throws IOException, ClassNotFoundException {
        EventMetadata metadata = metadata();

        assertEquals(metadata, deserialize(serialize(metadata)));
    }

    private static EventMetadata metadata() {
        return new EventMetadata(
                UUID.randomUUID(),
                Instant.parse("2026-08-03T12:00:00Z"),
                UuidEntityId.of(UUID.randomUUID()),
                "Order",
                "OrderPlaced",
                new Version(2));
    }

    private static byte[] serialize(Object value) throws IOException {
        try (ByteArrayOutputStream output = new ByteArrayOutputStream();
                ObjectOutputStream objectOutput = new ObjectOutputStream(output)) {
            objectOutput.writeObject(value);
            return output.toByteArray();
        }
    }

    private static Object deserialize(byte[] value) throws IOException, ClassNotFoundException {
        try (ObjectInputStream input = new ObjectInputStream(new ByteArrayInputStream(value))) {
            return input.readObject();
        }
    }
}
