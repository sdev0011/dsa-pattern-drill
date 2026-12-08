package drill.p15_bits.s2_mask;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class MaximumProductOfWordLengthsTest {
    @Test void example() { assertEquals(16, new MaximumProductOfWordLengths().maxProduct(new String[] {"abcw", "baz", "foo", "bar", "xtfn", "abcdef"})); }
    @Test void second() { assertEquals(4, new MaximumProductOfWordLengths().maxProduct(new String[] {"a", "ab", "abc", "d", "cd", "bcd", "abcd"})); }
    @Test void none() { assertEquals(0, new MaximumProductOfWordLengths().maxProduct(new String[] {"a", "aa", "aaa", "aaaa"})); }
}
