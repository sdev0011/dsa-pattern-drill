package drill.p14_strings.s2_hash;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class LongestHappyPrefixTest {
    @Test void level() { assertEquals("l", new LongestHappyPrefix().longestPrefix("level")); }
    @Test void overlapping() { assertEquals("abab", new LongestHappyPrefix().longestPrefix("ababab")); }
    @Test void single() { assertEquals("", new LongestHappyPrefix().longestPrefix("a")); }
    @Test void fallback() { assertEquals("aab", new LongestHappyPrefix().longestPrefix("aabaaab")); }
}
