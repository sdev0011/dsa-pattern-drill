package drill.p02_sliding_window.s1_fixed;

import java.util.*;
import drill.common.*;

/*
 * Permutation in String  (Medium)
 * Pattern: Sliding window  >  Fixed length
 *
 * PROBLEM
 * Given two lowercase strings s1 and s2, return true if s2 contains a permutation of s1,
 * that is, some contiguous substring of s2 that uses exactly the same letters as s1, the
 * same number of times each, in any order.
 *
 * HINT
 * Does any window of s2 of length s1.length() have the same character counts as s1?
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  s1 = "ab", s2 = "eidbaooo"
 *     Output: true
 *     Explanation: s2 contains "ba", which is a rearrangement of "ab".
 *
 *   Example 2
 *     Input:  s1 = "ab", s2 = "eidboaoo"
 *     Output: false
 *
 * CONSTRAINTS
 *   - 1 <= s1.length, s2.length <= 10^4
 *   - lowercase English letters
 *
 * Target: O(n) time, O(1) alphabet
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * k is no longer fixed. Switch to the shrink template. Do not keep a deque unless the
 * question asks for the max inside every window.
 *   Which line of your code breaks?
 */
public class PermutationInString {
    public boolean checkInclusion(String s1, String s2) {
        throw new UnsupportedOperationException("TODO");
    }
}
