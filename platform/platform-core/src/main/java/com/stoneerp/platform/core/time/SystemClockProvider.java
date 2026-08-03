package com.stoneerp.platform.core.time;

import java.time.Clock;
import java.time.Instant;

/** A {@link ClockProvider} that obtains time from the system UTC clock. */
public final class SystemClockProvider implements ClockProvider {

    private final Clock clock;

    /** Creates a provider backed by {@link Clock#systemUTC()}. */
    public SystemClockProvider() {
        this.clock = Clock.systemUTC();
    }

    /**
     * Returns the current instant from the system UTC clock.
     *
     * @return the current system instant
     */
    @Override
    public Instant now() {
        return clock.instant();
    }
}
