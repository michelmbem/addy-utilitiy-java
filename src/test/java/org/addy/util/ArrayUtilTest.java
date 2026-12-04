package org.addy.util;

import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class ArrayUtilTest {
    private static final String[] ARRAY = {"one", "two", "three"};

    @Test
    void isEmptyWorks() {
        assertTrue(ArrayUtil.isEmpty((byte[]) null));
        assertTrue(ArrayUtil.isEmpty(new Object[0]));
        assertTrue(ArrayUtil.isEmpty(new String[] {}));
        assertTrue(ArrayUtil.isEmpty(new float[0]));
        assertTrue(ArrayUtil.isEmpty(new long[] {}));
    }

    @Test
    void equalsWorks() {
        assertTrue(ArrayUtil.equals((byte[]) null, null));
        assertTrue(ArrayUtil.equals(ARRAY, "one two three".split(" ")));
    }

    @Test
    void firstWorks() {
        assertEquals("one", ArrayUtil.first(ARRAY).orElse("four"));
    }

    @Test
    void lastWorks() {
        assertEquals("three", ArrayUtil.last(ARRAY).orElse("zero"));
    }

    @Test
    void requireFirstWorks() {
        assertEquals("one", ArrayUtil.requireFirst(ARRAY));
        assertThrows(NoSuchElementException.class, () -> ArrayUtil.requireFirst(new Object[0]));
    }

    @Test
    void requireLastWorks() {
        assertEquals("three", ArrayUtil.requireLast(ARRAY));
        assertThrows(NoSuchElementException.class, () -> ArrayUtil.requireLast(new int[] {}));
    }

    @Test
    void requireFirstElseWorks() {
        assertEquals("four", ArrayUtil.requireFirstElse(new String[0], "four"));
    }

    @Test
    void requireLastElseWorks() {
        assertEquals("four", ArrayUtil.requireLastElse(new String[0], "four"));
    }
}
