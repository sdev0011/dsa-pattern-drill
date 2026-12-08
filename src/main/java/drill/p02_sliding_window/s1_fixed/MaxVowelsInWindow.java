package drill.p02_sliding_window.s1_fixed;

import java.util.*;
import drill.common.*;

/*
 * Maximum Number of Vowels  (Medium)
 * Pattern: Sliding window  >  Fixed length
 *
 * PROBLEM
 * s is lowercase. Return the maximum number of vowels (a, e, i, o, u) in any substring of
 * length k.
 *
 * NOTE
 * Fixed window of length k. Maximum vowels inside any window. The left side falls off
 * exactly k steps later; there is no validity predicate.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  s = "abciiidef", k = 3
 *     Output: 3
 *
 *   Example 2
 *     Input:  s = "aeiou", k = 2
 *     Output: 2
 *
 * CONSTRAINTS
 *   - 1 <= s.length <= 10^5
 *   - s is lowercase English letters
 *   - 1 <= k <= s.length
 *
 * Target: O(n) time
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
public class MaxVowelsInWindow {
    public int maxVowels(String s, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
