package drill.p14_strings.s2_hash;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class LongestDuplicateSubstringTest {
    private static void check(int expectedLength, String s) {
        String got = new LongestDuplicateSubstring().longestDupSubstring(s);
        assertEquals(expectedLength, got.length(), "length of " + got);
        if (expectedLength > 0) { int first = s.indexOf(got); assertTrue(first >= 0 && s.indexOf(got, first + 1) >= 0, got + " does not occur twice"); }
    }
    @Test void banana() { check(3, "banana"); }
    @Test void none() { check(0, "abcd"); }
    @Test void pair() { check(1, "aa"); }
    @Test void repeatedBlock() { check(2, "abab"); }
    @Test void large() { check(19_999, "a".repeat(20_000)); }
}
