package com.stoneerp.platform.core.aggregate;

import com.stoneerp.platform.core.identity.EntityId;
import com.stoneerp.platform.core.version.Version;
import java.util.Objects;

/**
 * Aggregate root with an optimistic-lock version maintained independently of persistence technology.
 *
 * @param <ID> the aggregate identity type
 */
public abstract class VersionedAggregateRoot<ID extends EntityId<?>> extends AggregateRoot<ID> {

    private Version version;

    /**
     * Creates an aggregate at the initial version.
     *
     * @param id the non-null aggregate identity
     */
    protected VersionedAggregateRoot(ID id) {
        this(id, Version.initial());
    }

    /**
     * Creates an aggregate at a supplied version.
     *
     * @param id the non-null aggregate identity
     * @param version the non-null optimistic version
     */
    protected VersionedAggregateRoot(ID id, Version version) {
        super(id);
        this.version = Objects.requireNonNull(version, "version must not be null");
    }

    /**
     * Returns the current optimistic version.
     *
     * @return the immutable version value
     */
    public final Version version() {
        return version;
    }

    /**
     * Advances the aggregate optimistic version.
     *
     * @return the incremented version
     */
    protected final Version incrementVersion() {
        version = version.next();
        return version;
    }
}
