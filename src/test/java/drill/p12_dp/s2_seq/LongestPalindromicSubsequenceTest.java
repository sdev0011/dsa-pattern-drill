package drill.p12_dp.s2_seq;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class LongestPalindromicSubsequenceTest {
    @Test void example() { assertEquals(4, new LongestPalindromicSubsequence().longestPalindromeSubseq("bbbab")); }
    @Test void second() { assertEquals(2, new LongestPalindromicSubsequence().longestPalindromeSubseq("cbbd")); }
    @Test void single() { assertEquals(1, new LongestPalindromicSubsequence().longestPalindromeSubseq("a")); }
    @Test void notSubstring() { assertEquals(5, new LongestPalindromicSubsequence().longestPalindromeSubseq("agbdba")); }
}
