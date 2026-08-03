package com.stoneerp.platform.core.result;

/** Classifies a problem by its broad technical or business-facing nature. */
public enum ProblemCategory {
    /** Invalid input or state supplied to an operation. */
    VALIDATION,
    /** A business rule prevented the requested operation. */
    BUSINESS,
    /** The caller is not authenticated or authorized. */
    SECURITY,
    /** A requested resource or capability does not exist. */
    NOT_FOUND,
    /** The operation conflicts with current state or concurrency. */
    CONFLICT,
    /** An unexpected technical failure occurred. */
    TECHNICAL
}
