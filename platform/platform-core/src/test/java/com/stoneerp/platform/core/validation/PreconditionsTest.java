package com.stoneerp.platform.core.validation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.stoneerp.platform.core.exception.ValidationException;
import java.util.List;
import org.junit.jupiter.api.Test;

class PreconditionsTest {

    @Test
    void returnsValidatedReferenceValues() {
        String text = "name";
        List<String> values = List.of("value");

        assertSame(text, Preconditions.notNull(text));
        assertSame(text, Preconditions.notBlank(text));
        assertSame(values, Preconditions.notEmpty(values));
    }

    @Test
    void returnsValidatedNumericAndBooleanValues() {
        assertEquals(1, Preconditions.positive(1));
        assertEquals(0, Preconditions.nonNegative(0));
        assertEquals(true, Preconditions.state(true));
        assertEquals(true, Preconditions.isTrue(true));
        assertEquals(false, Preconditions.isFalse(false));
    }

    @Test
    void usesCentralizedDefaultMessagesOnFailure() {
        assertMessage(ValidationMessages.NOT_NULL, () -> Preconditions.notNull(null));
        assertMessage(ValidationMessages.NOT_BLANK, () -> Preconditions.notBlank(" "));
        assertMessage(ValidationMessages.NOT_EMPTY, () -> Preconditions.notEmpty(List.of()));
        assertMessage(ValidationMessages.POSITIVE, () -> Preconditions.positive(0));
        assertMessage(ValidationMessages.NON_NEGATIVE, () -> Preconditions.nonNegative(-1));
        assertMessage(ValidationMessages.STATE, () -> Preconditions.state(false));
        assertMessage(ValidationMessages.IS_TRUE, () -> Preconditions.isTrue(false));
        assertMessage(ValidationMessages.IS_FALSE, () -> Preconditions.isFalse(true));
    }

    private static void assertMessage(String message, Runnable action) {
        ValidationException exception = assertThrows(ValidationException.class, action::run);
        assertEquals(message, exception.getMessage());
    }
}
