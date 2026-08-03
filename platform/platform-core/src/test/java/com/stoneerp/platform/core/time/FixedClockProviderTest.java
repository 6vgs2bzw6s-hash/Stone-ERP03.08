package com.stoneerp.platform.core.time;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.Instant;
import org.junit.jupiter.api.Test;

class FixedClockProviderTest {

    @Test
    void alwaysReturnsConfiguredInstant() {
        Instant instant = Instant.parse("2026-08-03T10:15:30Z");
        FixedClockProvider provider = new FixedClockProvider(instant);

        assertEquals(instant, provider.now());
        assertEquals(instant, provider.now());
    }

    @Test
    void rejectsNullInstant() {
        assertThrows(NullPointerException.class, () -> new FixedClockProvider(null));
    }
}
