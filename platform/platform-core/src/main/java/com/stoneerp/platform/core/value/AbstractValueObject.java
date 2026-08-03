package com.stoneerp.platform.core.value;

import java.io.Serial;
import java.util.List;
import java.util.Objects;

/**
 * Generic base class for immutable value objects with class-sensitive equality.
 *
 * <p>Subclasses define the ordered components that form their value. Components must themselves
 * be immutable or defensively copied before they are returned. Equality never crosses concrete
 * value-object types, even when two types expose equal components.
 *
 * @param <T> the concrete self type
 */
public abstract class AbstractValueObject<T extends AbstractValueObject<T>> implements ValueObject {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Returns the immutable components that determine this value object's equality.
     *
     * @return ordered equality components
     */
    protected abstract List<?> equalityComponents();

    /**
     * Tests whether this value has the same value as another instance of the same concrete type.
     *
     * @param other the non-null value object to compare
     * @return {@code true} when the values are equal
     */
    public final boolean sameValueAs(T other) {
        return equals(Objects.requireNonNull(other, "other must not be null"));
    }

    /** {@inheritDoc} */
    @Override
    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        AbstractValueObject<?> valueObject = (AbstractValueObject<?>) other;
        return equalityComponents().equals(valueObject.equalityComponents());
    }

    /** {@inheritDoc} */
    @Override
    public final int hashCode() {
        return equalityComponents().hashCode();
    }

    /** {@inheritDoc} */
    @Override
    public final String toString() {
        return getClass().getSimpleName() + equalityComponents();
    }
}
