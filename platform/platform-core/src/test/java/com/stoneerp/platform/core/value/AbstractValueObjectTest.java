package com.stoneerp.platform.core.value;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AbstractValueObjectTest {

    @Test
    void comparesObjectsByConcreteTypeAndComponents() {
        SampleValue first = new SampleValue("key", 1);
        SampleValue same = new SampleValue("key", 1);
        SampleValue different = new SampleValue("key", 2);

        assertEquals(first, same);
        assertEquals(first.hashCode(), same.hashCode());
        assertFalse(first.equals(different));
        assertTrue(first.sameValueAs(same));
        assertFalse(first.equals(new OtherSampleValue("key", 1)));
    }

    @Test
    void rendersTypeAndComponentsAndRejectsNullComparison() {
        SampleValue value = new SampleValue("key", 1);

        assertEquals("SampleValue[key, 1]", value.toString());
        assertThrows(NullPointerException.class, () -> value.sameValueAs(null));
    }

    private static final class SampleValue extends AbstractValueObject<SampleValue> {

        private final String key;
        private final int number;

        private SampleValue(String key, int number) {
            this.key = key;
            this.number = number;
        }

        @Override
        protected List<?> equalityComponents() {
            return List.of(key, number);
        }
    }

    private static final class OtherSampleValue extends AbstractValueObject<OtherSampleValue> {

        private final String key;
        private final int number;

        private OtherSampleValue(String key, int number) {
            this.key = key;
            this.number = number;
        }

        @Override
        protected List<?> equalityComponents() {
            return List.of(key, number);
        }
    }
}
