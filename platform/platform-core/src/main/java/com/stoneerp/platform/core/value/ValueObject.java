package com.stoneerp.platform.core.value;

import java.io.Serializable;

/**
 * Marker interface for immutable values defined by their content rather than by a persistent
 * identity.
 *
 * <p>Implementations must provide stable value equality and must not expose mutable state.
 */
public interface ValueObject extends Serializable {
}
