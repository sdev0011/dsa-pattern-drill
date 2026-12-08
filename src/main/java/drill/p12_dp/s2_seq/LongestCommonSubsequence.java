package drill.p12_dp.s2_seq;

import java.util.*;
import drill.common.*;

/*
 * Longest Common Subsequence  (Medium)
 * Pattern: Dynamic programming  >  Sequences and two strings
 *
 * PROBLEM
 * Given two strings a and b, return the length of their longest common subsequence: the
 * longest string that appears in both, in order, though not necessarily in consecutive
 * positions. Return 0 if they share nothing.
 *
 * HINT
 * Length of the LCS of two strings. If a follow-up asks for the string, store parents and
 * walk from (n, m) back to (0, 0).
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  a = "abcde", b = "ace"
 *     Output: 3
 *     Explanation: "ace" appears in both strings in order.
 *
 *   Example 2
 *     Input:  a = "abc", b = "abc"
 *     Output: 3
 *
 * CONSTRAINTS
 *   - 1 <= a.length, b.length <= 1000
 *   - English letters
 *
 * Target: O(nm) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * You must return the subsequence, not its length. Parent pointers or a predecessor index,
 * then walk backward. The tails array still does not store the answer.
 *   Which line of your code breaks?
 */
public class LongestCommonSubsequence {
    public int longestCommonSubsequence(String a, String b) {
        throw new UnsupportedOperationException("TODO");
    }
}
