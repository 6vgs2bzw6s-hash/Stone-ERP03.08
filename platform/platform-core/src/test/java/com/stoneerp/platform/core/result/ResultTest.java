package com.stoneerp.platform.core.result;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.Test;

class ResultTest {

    private static final Problem PROBLEM = problem();

    @Test
    void createsSuccessAndFailure() {
        assertInstanceOf(Success.class, Result.success("value"));
        assertInstanceOf(Failure.class, Result.failure(PROBLEM));
    }

    @Test
    void rejectsNullSuccessValueAndProblem() {
        assertThrows(NullPointerException.class, () -> Result.success(null));
        assertThrows(NullPointerException.class, () -> Result.failure(null));
    }

    @Test
    void mapsOnlySuccess() {
        Result<Integer> success = Result.success("abcd").map(String::length);
        Result<Integer> failure = Result.<String>failure(PROBLEM).map(String::length);

        assertEquals(4, success.orElseThrow());
        assertSame(PROBLEM, assertInstanceOf(Failure.class, failure).problem());
    }

    @Test
    void flatMapsOnlySuccess() {
        Result<Integer> success = Result.success("4").flatMap(value -> Result.success(Integer.parseInt(value)));
        Result<Integer> failure = Result.<String>failure(PROBLEM).flatMap(value -> Result.success(value.length()));

        assertEquals(4, success.orElseThrow());
        assertSame(PROBLEM, assertInstanceOf(Failure.class, failure).problem());
    }

    @Test
    void rejectsNullFlatMapResult() {
        assertThrows(NullPointerException.class, () -> Result.success("value").flatMap(value -> null));
    }

    @Test
    void recoversOnlyFailure() {
        assertEquals("value", Result.success("value").recover(problem -> "fallback").orElseThrow());
        assertEquals("fallback", Result.<String>failure(PROBLEM).recover(problem -> "fallback").orElseThrow());
    }

    @Test
    void foldsTheActiveBranch() {
        assertEquals("success:value", Result.success("value").fold(value -> "success:" + value, problem -> "failure"));
        assertEquals("failure:INVALID", Result.<String>failure(PROBLEM).fold(value -> "success", problem -> "failure:" + problem.code().value()));
    }

    @Test
    void filtersSuccessAndPreservesFailure() {
        Result<Integer> retained = Result.success(4).filter(value -> value % 2 == 0, () -> PROBLEM);
        Result<Integer> rejected = Result.success(3).filter(value -> value % 2 == 0, () -> PROBLEM);
        Result<Integer> originalFailure = Result.<Integer>failure(PROBLEM).filter(value -> true, () -> problem());

        assertEquals(4, retained.orElseThrow());
        assertSame(PROBLEM, assertInstanceOf(Failure.class, rejected).problem());
        assertSame(PROBLEM, assertInstanceOf(Failure.class, originalFailure).problem());
    }

    @Test
    void invokesSuccessAndFailureSideEffectsOnlyForTheirBranches() {
        AtomicReference<String> successValue = new AtomicReference<>();
        AtomicReference<Problem> failureValue = new AtomicReference<>();
        Result<String> success = Result.success("value");
        Result<String> failure = Result.failure(PROBLEM);

        assertSame(success, success.peek(successValue::set).ifSuccess(successValue::set).ifFailure(failureValue::set));
        assertSame(failure, failure.peek(successValue::set).ifSuccess(successValue::set).ifFailure(failureValue::set));
        assertEquals("value", successValue.get());
        assertSame(PROBLEM, failureValue.get());
    }

    @Test
    void returnsFallbackValuesOnlyForFailure() {
        AtomicInteger supplierCalls = new AtomicInteger();

        assertEquals("value", Result.success("value").orElse("fallback"));
        assertEquals("fallback", Result.<String>failure(PROBLEM).orElse("fallback"));
        assertEquals("value", Result.success("value").orElseGet(() -> {
            supplierCalls.incrementAndGet();
            return "fallback";
        }));
        assertEquals("fallback", Result.<String>failure(PROBLEM).orElseGet(() -> {
            supplierCalls.incrementAndGet();
            return "fallback";
        }));
        assertEquals(1, supplierCalls.get());
    }

    @Test
    void escalatesFailureOnlyWhenExplicitlyRequested() {
        assertEquals("value", Result.success("value").orElseThrow());

        ProblemException exception = assertThrows(ProblemException.class, () -> Result.<String>failure(PROBLEM).orElseThrow());
        assertSame(PROBLEM, exception.problem());
    }

    @Test
    void exposesRecordValueAndProblem() {
        assertEquals("value", new Success<>("value").value());
        assertSame(PROBLEM, new Failure<String>(PROBLEM).problem());
        assertFalse(new Success<>("value").equals(new Success<>("other")));
    }

    private static Problem problem() {
        return Problem.builder()
                .code(ProblemCode.of("INVALID"))
                .message("Invalid value")
                .category(ProblemCategory.VALIDATION)
                .build();
    }
}
