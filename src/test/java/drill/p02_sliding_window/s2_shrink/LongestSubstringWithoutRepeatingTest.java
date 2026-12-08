package drill.p02_sliding_window.s2_shrink;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class LongestSubstringWithoutRepeatingTest {
    @Test void example() { assertEquals(3, new LongestSubstringWithoutRepeating().lengthOfLongestSubstring("abcabcbb")); }
    @Test void allSame() { assertEquals(1, new LongestSubstringWithoutRepeating().lengthOfLongestSubstring("bbbbb")); }
    @Test void middle() { assertEquals(3, new LongestSubstringWithoutRepeating().lengthOfLongestSubstring("pwwkew")); }
    @Test void empty() { assertEquals(0, new LongestSubstringWithoutRepeating().lengthOfLongestSubstring("")); }
    @Test void leftNeverMovesBack() { assertEquals(2, new LongestSubstringWithoutRepeating().lengthOfLongestSubstring("abba")); }
}
