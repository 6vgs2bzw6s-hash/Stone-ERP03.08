package com.stoneerp.platform.core.result;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * An immutable outcome of an operation that either contains a non-null value or a {@link Problem}.
 *
 * <p>Use {@code Result} for expected outcomes that callers must handle deliberately. Do not use it
 * to conceal programming errors or unrecoverable JVM failures.
 *
 * @param <T> the successful value type
 */
public sealed interface Result<T> permits Success, Failure {

    /**
     * Creates a successful result.
     *
     * @param value the non-null value
     * @param <T> the value type
     * @return a success result
     */
    static <T> Result<T> success(T value) {
        return new Success<>(value);
    }

    /**
     * Creates a failed result.
     *
     * @param problem the non-null problem
     * @param <T> the value type
     * @return a failure result
     */
    static <T> Result<T> failure(Problem problem) {
        return new Failure<>(problem);
    }

    /**
     * Folds this result into one value by applying exactly one branch function.
     *
     * @param onSuccess function applied to a success value
     * @param onFailure function applied to a problem
     * @param <U> the folded value type
     * @return the folded value
     */
    <U> U fold(
            Function<? super T, ? extends U> onSuccess,
            Function<? super Problem, ? extends U> onFailure);

    /**
     * Transforms a success value while preserving a failure unchanged.
     *
     * @param mapper the non-null success mapper
     * @param <U> the mapped value type
     * @return a mapped result
     */
    default <U> Result<U> map(Function<? super T, ? extends U> mapper) {
        Objects.requireNonNull(mapper, "mapper must not be null");
        return fold(value -> Result.success(mapper.apply(value)), Result::failure);
    }

    /**
     * Transforms a success value with a result-producing function, avoiding nested results.
     *
     * @param mapper the non-null result-producing mapper
     * @param <U> the mapped value type
     * @return the mapped result
     */
    default <U> Result<U> flatMap(Function<? super T, ? extends Result<U>> mapper) {
        Objects.requireNonNull(mapper, "mapper must not be null");
        return fold(value -> Objects.requireNonNull(mapper.apply(value), "mapper result must not be null"), Result::failure);
    }

    /**
     * Converts a failure to success using a recovery value while leaving a success unchanged.
     *
     * @param recovery the non-null recovery function
     * @return a successful result when recovery is needed
     */
    default Result<T> recover(Function<? super Problem, ? extends T> recovery) {
        Objects.requireNonNull(recovery, "recovery must not be null");
        return fold(Result::success, problem -> Result.success(recovery.apply(problem)));
    }

    /**
     * Retains a success only when it matches a predicate; otherwise creates a supplied failure.
     *
     * @param predicate the non-null success predicate
     * @param problemSupplier supplies a non-null problem when the predicate fails
     * @return this success, the supplied failure, or the original failure
     */
    default Result<T> filter(
            Predicate<? super T> predicate, Supplier<? extends Problem> problemSupplier) {
        Objects.requireNonNull(predicate, "predicate must not be null");
        Objects.requireNonNull(problemSupplier, "problemSupplier must not be null");
        return fold(
                value -> predicate.test(value)
                        ? this
                        : Result.failure(Objects.requireNonNull(problemSupplier.get(), "problem must not be null")),
                Result::failure);
    }

    /**
     * Performs a side effect for a success value and returns this result unchanged.
     *
     * @param action the non-null success action
     * @return this result
     */
    default Result<T> peek(Consumer<? super T> action) {
        return ifSuccess(action);
    }

    /**
     * Performs a side effect only for a success value and returns this result unchanged.
     *
     * @param action the non-null success action
     * @return this result
     */
    default Result<T> ifSuccess(Consumer<? super T> action) {
        Objects.requireNonNull(action, "action must not be null");
        fold(
                value -> {
                    action.accept(value);
                    return null;
                },
                problem -> null);
        return this;
    }

    /**
     * Performs a side effect only for a failure and returns this result unchanged.
     *
     * @param action the non-null failure action
     * @return this result
     */
    default Result<T> ifFailure(Consumer<? super Problem> action) {
        Objects.requireNonNull(action, "action must not be null");
        fold(
                value -> null,
                problem -> {
                    action.accept(problem);
                    return null;
                });
        return this;
    }

    /**
     * Returns the success value or a fallback value.
     *
     * @param fallback the non-null fallback
     * @return the success value or fallback
     */
    default T orElse(T fallback) {
        return fold(Function.identity(), problem -> Objects.requireNonNull(fallback, "fallback must not be null"));
    }

    /**
     * Returns the success value or obtains a fallback lazily.
     *
     * @param supplier the non-null fallback supplier
     * @return the success value or supplied fallback
     */
    default T orElseGet(Supplier<? extends T> supplier) {
        Objects.requireNonNull(supplier, "supplier must not be null");
        return fold(Function.identity(), problem -> Objects.requireNonNull(supplier.get(), "fallback must not be null"));
    }

    /**
     * Returns the success value or explicitly escalates the problem as a {@link ProblemException}.
     *
     * @return the success value
     * @throws ProblemException if this result is a failure
     */
    default T orElseThrow() {
        return fold(
                Function.identity(),
                problem -> {
                    throw new ProblemException(problem);
                });
    }
}
