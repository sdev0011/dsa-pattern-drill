package drill.p02_sliding_window.s1_fixed;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class MaxVowelsInWindowTest {
    @Test void example() { assertEquals(3, new MaxVowelsInWindow().maxVowels("abciiidef", 3)); }
    @Test void allVowels() { assertEquals(2, new MaxVowelsInWindow().maxVowels("aeiou", 2)); }
    @Test void leetcode() { assertEquals(2, new MaxVowelsInWindow().maxVowels("leetcode", 3)); }
    @Test void none() { assertEquals(0, new MaxVowelsInWindow().maxVowels("rhythms", 4)); }
}
