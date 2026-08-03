package com.stoneerp.platform.core.result;

import java.util.Objects;
import java.util.function.Function;

/** An immutable {@link Result} containing a non-null successful value. */
public record Success<T>(T value) implements Result<T> {

    /**
     * Creates a success value.
     *
     * @param value the non-null value
     */
    public Success {
        Objects.requireNonNull(value, "value must not be null");
    }

    /** {@inheritDoc} */
    @Override
    public <U> U fold(
            Function<? super T, ? extends U> onSuccess,
            Function<? super Problem, ? extends U> onFailure) {
        Objects.requireNonNull(onSuccess, "onSuccess must not be null");
        Objects.requireNonNull(onFailure, "onFailure must not be null");
        return onSuccess.apply(value);
    }
}
