package com.example.checkiftwostringsdifferbyonecharacter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StringDifferByOneCheckerTest {

    private final StringDifferByOneChecker checker = new StringDifferByOneChecker();

    @Test
    void shouldReturnTrueWhenStringsDifferAtExactlyOnePosition() {
        assertTrue(checker.differByOne("abc", "abd"));
    }

    @Test
    void shouldReturnFalseWhenStringsAreIdentical() {
        assertFalse(checker.differByOne("abc", "abc"));
    }

    @Test
    void shouldReturnFalseWhenStringsDifferAtMoreThanOnePosition() {
        assertFalse(checker.differByOne("abc", "axy"));
    }

    @Test
    void shouldReturnFalseWhenStringsHaveDifferentLengths() {
        assertFalse(checker.differByOne("abc", "ab"));
    }

    @Test
    void shouldHandleSingleCharacterStrings() {
        assertTrue(checker.differByOne("a", "b"));
    }

    @Test
    void shouldReturnFalseForEmptyStrings() {
        assertFalse(checker.differByOne("", ""));
    }

    @Test
    void shouldReturnFalseWhenEitherInputIsNull() {
        assertFalse(checker.differByOne(null, "abc"));
        assertFalse(checker.differByOne("abc", null));
        assertFalse(checker.differByOne(null, null));
    }
}
