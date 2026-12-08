package drill.p02_sliding_window.s1_fixed;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class FindAllAnagramsTest {
    @Test void example() { assertEquals(List.of(0, 6), new FindAllAnagrams().findAnagrams("cbaebabacd", "abc")); }
    @Test void overlapping() { assertEquals(List.of(0, 1, 2), new FindAllAnagrams().findAnagrams("abab", "ab")); }
    @Test void patternLonger() { assertEquals(List.of(), new FindAllAnagrams().findAnagrams("a", "ab")); }
    @Test void repeatedLetters() { assertEquals(List.of(1), new FindAllAnagrams().findAnagrams("baa", "aa")); }
}
