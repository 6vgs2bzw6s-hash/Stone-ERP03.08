package com.stoneerp.platform.core.result;

import java.io.Serial;
import java.util.Objects;

/**
 * Runtime exception used only when a {@link Result} failure is explicitly escalated at a boundary.
 */
public final class ProblemException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    private final Problem problem;

    /**
     * Creates an exception that exposes the problem message and optional diagnostic cause.
     *
     * @param problem the non-null problem to escalate
     */
    public ProblemException(Problem problem) {
        super(Objects.requireNonNull(problem, "problem must not be null").message(), problem.cause().orElse(null));
        this.problem = problem;
    }

    /**
     * Returns the represented problem.
     *
     * @return the immutable problem
     */
    public Problem problem() {
        return problem;
    }
}
