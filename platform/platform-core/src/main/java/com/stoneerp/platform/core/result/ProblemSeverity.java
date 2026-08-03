package com.stoneerp.platform.core.result;

/** Indicates the operational severity of a {@link Problem}. */
public enum ProblemSeverity {
    /** Informational condition that does not indicate an error. */
    INFO,
    /** Condition that should be observed but may permit continued work. */
    WARNING,
    /** Operation failure requiring caller handling. */
    ERROR,
    /** Severe failure requiring urgent operational attention. */
    CRITICAL
}
