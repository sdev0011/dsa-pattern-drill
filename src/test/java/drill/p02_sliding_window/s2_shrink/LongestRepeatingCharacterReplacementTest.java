package drill.p02_sliding_window.s2_shrink;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class LongestRepeatingCharacterReplacementTest {
    @Test void example() { assertEquals(4, new LongestRepeatingCharacterReplacement().characterReplacement("ABAB", 2)); }
    @Test void oneChange() { assertEquals(4, new LongestRepeatingCharacterReplacement().characterReplacement("AABABBA", 1)); }
    @Test void single() { assertEquals(1, new LongestRepeatingCharacterReplacement().characterReplacement("A", 0)); }
    @Test void allDifferent() { assertEquals(2, new LongestRepeatingCharacterReplacement().characterReplacement("ABCDE", 1)); }
}
