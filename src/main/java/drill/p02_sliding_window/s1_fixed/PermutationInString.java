package drill.p02_sliding_window.s1_fixed;

import java.util.*;
import drill.common.*;

/*
 * Permutation in String  (Medium)
 * Pattern: Sliding window  >  Fixed length
 *
 * PROBLEM
 * Lowercase strings. Return true if some substring of s2 is a permutation of s1.
 *
 * NOTE
 * Does any window of s2 of length s1.length() have the same character counts as s1?
 *
 * EXAMPLES
 *   Example 1
 *     Input:  s1 = "ab", s2 = "eidbaooo"
 *     Output: true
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
