package drill.p14_strings.s2_hash;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class FirstOccurrenceTest {
    @Test void atStart() { assertEquals(0, new FirstOccurrence().strStr("sadbutsad", "sad")); }
    @Test void missing() { assertEquals(-1, new FirstOccurrence().strStr("leetcode", "leeto")); }
    @Test void middle() { assertEquals(2, new FirstOccurrence().strStr("hello", "ll")); }
    @Test void needsFallback() { assertEquals(3, new FirstOccurrence().strStr("aaaaab", "aab")); }
    @Test void needleLonger() { assertEquals(-1, new FirstOccurrence().strStr("a", "aa")); }
}
