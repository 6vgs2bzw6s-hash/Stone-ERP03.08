package com.stoneerp.platform.core.identity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class UuidEntityIdTest {

    @Test
    void createsIdentifiersThroughBothFactories() {
        UUID value = UUID.randomUUID();

        EntityId<String> fromInterface = EntityId.of(value);
        UuidEntityId<String> fromImplementation = UuidEntityId.of(value);

        assertEquals(value, fromInterface.value());
        assertEquals(fromInterface, fromImplementation);
        assertInstanceOf(UuidEntityId.class, fromInterface);
    }

    @Test
    void createsAndParsesRandomIdentifiers() {
        UuidEntityId<String> random = EntityId.random();
        UuidEntityId<String> parsed = EntityId.parse(random.toString());

        assertNotNull(random.value());
        assertEquals(random, parsed);
    }

    @Test
    void usesUuidValueEqualityAndCanonicalText() {
        UUID value = UUID.randomUUID();

        assertEquals(UuidEntityId.of(value), UuidEntityId.of(value));
        assertNotEquals(UuidEntityId.of(value), UuidEntityId.of(UUID.randomUUID()));
        assertEquals(value.toString(), UuidEntityId.of(value).toString());
    }

    @Test
    void rejectsNullAndInvalidUuidValues() {
        assertThrows(NullPointerException.class, () -> EntityId.of(null));
        assertThrows(IllegalArgumentException.class, () -> EntityId.parse("not-a-uuid"));
    }

    @Test
    void supportsJavaSerialization() throws IOException, ClassNotFoundException {
        UuidEntityId<String> identifier = UuidEntityId.random();

        assertEquals(identifier, deserialize(serialize(identifier)));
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
