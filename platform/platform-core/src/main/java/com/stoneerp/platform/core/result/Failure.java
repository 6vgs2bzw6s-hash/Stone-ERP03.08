package com.stoneerp.platform.core.result;

import java.util.Objects;
import java.util.function.Function;

/** An immutable {@link Result} containing a non-null {@link Problem}. */
public record Failure<T>(Problem problem) implements Result<T> {

    /**
     * Creates a failure result.
     *
     * @param problem the non-null problem
     */
    public Failure {
        Objects.requireNonNull(problem, "problem must not be null");
    }

    /** {@inheritDoc} */
    @Override
    public <U> U fold(
            Function<? super T, ? extends U> onSuccess,
            Function<? super Problem, ? extends U> onFailure) {
        Objects.requireNonNull(onSuccess, "onSuccess must not be null");
        Objects.requireNonNull(onFailure, "onFailure must not be null");
        return onFailure.apply(problem);
    }
}
