package org.addy.util;

import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class CollectionUtilTest {
    private static final Collection<String> LIST = List.of("one", "two", "three");

    @Test
    void isEmptyWorks() {
        assertTrue(CollectionUtil.isEmpty(null));
        assertTrue(CollectionUtil.isEmpty(new ArrayList<>()));
        assertTrue(CollectionUtil.isEmpty(new HashSet<>()));
        assertTrue(CollectionUtil.isEmpty(Collections.emptyList()));
        assertTrue(CollectionUtil.isEmpty(Collections.emptySet()));
    }

    @Test
    void firstWorks() {
        assertEquals("one", CollectionUtil.first(LIST).orElse("zero"));
    }

    @Test
    void requireFirstWorks() {
        assertEquals("one", CollectionUtil.requireFirst(LIST));
        assertThrows(NoSuchElementException.class, () -> CollectionUtil.requireFirst(Collections.emptyList()));
    }

    @Test
    void requireFirstElseWorks() {
        assertEquals("zero", CollectionUtil.requireFirstElse(List.of(), "zero"));
    }

    @Test
    void lastWorks() {
        assertEquals("three", CollectionUtil.last(LIST).orElse("four"));
    }

    @Test
    void requiredLastWorks() {
        assertEquals("three", CollectionUtil.requireLast(LIST));
        assertThrows(NoSuchElementException.class, () -> CollectionUtil.requireLast(Collections.emptySet()));
    }

    @Test
    void requireLastElseWorks() {
        assertEquals("four", CollectionUtil.requireLastElse(Set.of(), "four"));
    }

    @Test
    void toListWorks() {
        assertEquals(LIST, CollectionUtil.toList(LIST));
    }

    @Test
    void toSetWorks() {
        var theSet = new HashSet<>(LIST);
        assertEquals(theSet, CollectionUtil.toSet(LIST));
    }

    @Test
    void concatWorks() {
        var list2 = List.of("four", "five", "six");
        var list3 = List.of("seven", "eight");
        var expected = List.of("one", "two", "three", "four", "five", "six", "seven", "eight");
        assertEquals(expected, CollectionUtil.concat(LIST, list2, list3));
    }

    @Test
    void repeatWorks() {
        var expected = List.of(1, 1, 1, 1);
        assertEquals(expected, CollectionUtil.repeat(1, 4));
    }
}
