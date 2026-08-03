package com.stoneerp.platform.core.version;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class VersionTest {

    @Test
    void createsInitialVersion() {
        assertEquals(new Version(0), Version.initial());
    }

    @Test
    void advancesVersionWithoutMutatingOriginal() {
        Version version = new Version(4);

        assertEquals(new Version(5), version.next());
        assertEquals(new Version(4), version);
    }

    @Test
    void comparesByNumericValue() {
        assertEquals(-1, Integer.signum(new Version(1).compareTo(new Version(2))));
        assertEquals(0, new Version(2).compareTo(new Version(2)));
        assertEquals(1, Integer.signum(new Version(3).compareTo(new Version(2))));
    }

    @Test
    void rejectsNegativeValue() {
        assertThrows(IllegalArgumentException.class, () -> new Version(-1));
    }

    @Test
    void rejectsOverflowWhenAdvancing() {
        assertThrows(ArithmeticException.class, () -> new Version(Long.MAX_VALUE).next());
    }
}
