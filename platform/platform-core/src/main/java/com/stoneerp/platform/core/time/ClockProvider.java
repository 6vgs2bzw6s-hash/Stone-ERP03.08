package com.stoneerp.platform.core.time;

import java.time.Instant;

/** Provides the current instant without coupling callers to a system clock. */
public interface ClockProvider {

    /**
     * Returns the current instant.
     *
     * @return the current instant in UTC timeline semantics
     */
    Instant now();
}
