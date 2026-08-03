package com.stoneerp.platform.core.identifier;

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

class UuidIdentifierTest {

    @Test
    void createsAndExposesUuidValue() {
        UUID value = UUID.randomUUID();

        Identifier<String> identifier = Identifier.of(value);

        assertEquals(value, identifier.value());
        assertInstanceOf(UuidIdentifier.class, identifier);
    }

    @Test
    void parsesUuidText() {
        UUID value = UUID.randomUUID();

        UuidIdentifier<Integer> identifier = Identifier.parse(value.toString());

        assertEquals(value, identifier.value());
    }

    @Test
    void rejectsInvalidUuidText() {
        assertThrows(IllegalArgumentException.class, () -> UuidIdentifier.parse("not-a-uuid"));
    }

    @Test
    void rejectsNullUuidValue() {
        assertThrows(NullPointerException.class, () -> Identifier.of(null));
    }

    @Test
    void usesValueEquality() {
        UUID value = UUID.randomUUID();

        UuidIdentifier<String> first = UuidIdentifier.of(value);
        UuidIdentifier<String> second = UuidIdentifier.of(value);

        assertEquals(first, second);
        assertNotEquals(first, UuidIdentifier.of(UUID.randomUUID()));
    }

    @Test
    void generatesRandomIdentifier() {
        assertNotNull(UuidIdentifier.random().value());
    }

    @Test
    void supportsJavaSerialization() throws IOException, ClassNotFoundException {
        UuidIdentifier<String> identifier = UuidIdentifier.of(UUID.randomUUID());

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
