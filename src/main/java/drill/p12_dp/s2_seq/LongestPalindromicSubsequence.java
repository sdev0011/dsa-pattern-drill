package drill.p12_dp.s2_seq;

import java.util.*;
import drill.common.*;

/*
 * Longest Palindromic Subsequence  (Medium)
 * Pattern: Dynamic programming  >  Sequences and two strings
 *
 * PROBLEM
 * Given a string s, return the length of the longest subsequence of s that is a palindrome.
 * A subsequence may skip characters; it does not have to be contiguous.
 *
 * HINT
 * Not substring. LPS length is the LCS of the string and its reverse. A direct interval DP
 * on dp[l][r] is the same cost and is the form to reuse for burst-style problems.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  s = "bbbab"
 *     Output: 4
 *     Explanation: "bbbb" is a palindromic subsequence of length 4.
 *
 *   Example 2
 *     Input:  s = "cbbd"
 *     Output: 2
 *
 * CONSTRAINTS
 *   - 1 <= s.length <= 1000
 *   - lowercase English letters
 *
 * Target: O(n^2) time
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
public class LongestPalindromicSubsequence {
    public int longestPalindromeSubseq(String s) {
        throw new UnsupportedOperationException("TODO");
    }
}
