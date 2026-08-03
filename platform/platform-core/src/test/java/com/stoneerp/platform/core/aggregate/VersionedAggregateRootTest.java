package com.stoneerp.platform.core.aggregate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.stoneerp.platform.core.identity.UuidEntityId;
import com.stoneerp.platform.core.version.Version;
import org.junit.jupiter.api.Test;

class VersionedAggregateRootTest {

    @Test
    void startsAtInitialVersionAndIncrements() {
        TestVersionedAggregate aggregate = new TestVersionedAggregate(UuidEntityId.random());

        assertEquals(Version.initial(), aggregate.version());
        assertEquals(new Version(1), aggregate.advance());
        assertEquals(new Version(1), aggregate.version());
    }

    @Test
    void acceptsConfiguredVersionAndRejectsNullVersion() {
        UuidEntityId<Object> id = UuidEntityId.random();

        assertEquals(new Version(4), new TestVersionedAggregate(id, new Version(4)).version());
        assertThrows(NullPointerException.class, () -> new TestVersionedAggregate(id, null));
    }

    private static final class TestVersionedAggregate extends VersionedAggregateRoot<UuidEntityId<Object>> {

        private TestVersionedAggregate(UuidEntityId<Object> id) {
            super(id);
        }

        private TestVersionedAggregate(UuidEntityId<Object> id, Version version) {
            super(id, version);
        }

        private Version advance() {
            return incrementVersion();
        }
    }
}
