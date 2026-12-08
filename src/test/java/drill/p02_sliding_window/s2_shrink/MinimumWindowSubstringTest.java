package drill.p02_sliding_window.s2_shrink;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class MinimumWindowSubstringTest {
    @Test void example() { assertEquals("BANC", new MinimumWindowSubstring().minWindow("ADOBECODEBANC", "ABC")); }
    @Test void same() { assertEquals("a", new MinimumWindowSubstring().minWindow("a", "a")); }
    @Test void multiplicityMissing() { assertEquals("", new MinimumWindowSubstring().minWindow("a", "aa")); }
    @Test void multiplicity() { assertEquals("aaa", new MinimumWindowSubstring().minWindow("aaflslflsldkalskaaa", "aaa")); }
}
