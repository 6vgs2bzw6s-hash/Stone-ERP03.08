package com.stoneerp.platform.core.time;

import static org.junit.jupiter.api.Assertions.assertFalse;

import java.time.Instant;
import org.junit.jupiter.api.Test;

class SystemClockProviderTest {

    @Test
    void returnsAnInstantWithinTheObservedSystemInterval() {
        SystemClockProvider provider = new SystemClockProvider();
        Instant before = Instant.now();

        Instant actual = provider.now();

        Instant after = Instant.now();
        assertFalse(actual.isBefore(before));
        assertFalse(actual.isAfter(after));
    }
}
