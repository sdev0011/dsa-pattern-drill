package drill.p12_dp.s2_seq;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class LongestCommonSubsequenceTest {
    @Test void example() { assertEquals(3, new LongestCommonSubsequence().longestCommonSubsequence("abcde", "ace")); }
    @Test void same() { assertEquals(3, new LongestCommonSubsequence().longestCommonSubsequence("abc", "abc")); }
    @Test void none() { assertEquals(0, new LongestCommonSubsequence().longestCommonSubsequence("abc", "def")); }
    @Test void interleaved() { assertEquals(4, new LongestCommonSubsequence().longestCommonSubsequence("AGGTAB", "GXTXAYB")); }
}
