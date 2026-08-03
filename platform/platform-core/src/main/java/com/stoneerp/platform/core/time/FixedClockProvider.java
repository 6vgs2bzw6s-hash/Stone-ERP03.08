package com.stoneerp.platform.core.time;

import java.time.Instant;
import java.util.Objects;

/** A deterministic {@link ClockProvider} that always returns one fixed instant. */
public final class FixedClockProvider implements ClockProvider {

    private final Instant instant;

    /**
     * Creates a provider that always returns {@code instant}.
     *
     * @param instant the fixed instant
     */
    public FixedClockProvider(Instant instant) {
        this.instant = Objects.requireNonNull(instant, "instant must not be null");
    }

    /**
     * Returns the configured fixed instant.
     *
     * @return the configured instant
     */
    @Override
    public Instant now() {
        return instant;
    }
}
