package drill.p04_binary_search.s2_answer;

import java.util.*;
import drill.common.*;

/*
 * Koko Eating Bananas  (Medium)
 * Pattern: Binary search  >  Search on the answer
 *
 * PROBLEM
 * Each hour Koko eats up to `speed` bananas from one pile. Return the minimum integer speed
 * that finishes every pile within h hours. piles.length <= h. Piles go up to 1e9.
 *
 * NOTE
 * Minimize the integer eating speed so the piles are finished within h hours. Hours for a
 * pile are ceil(pile / speed). Speed is what you binary search.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  piles = {3, 6, 7, 11}, h = 8
 *     Output: 4
 *
 *   Example 2
 *     Input:  piles = {30, 11, 23, 4, 20}, h = 5
 *     Output: 30
 *
 * CONSTRAINTS
 *   - 1 <= piles.length <= h <= 10^9
 *   - 1 <= piles[i] <= 10^9
 *
 * Target: O(n log S) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * The feasibility check is no longer monotonic. Binary search is invalid; say so before
 * writing code.
 *   Which line of your code breaks?
 */
public class KokoEatingBananas {
    public int minEatingSpeed(int[] piles, int h) {
        throw new UnsupportedOperationException("TODO");
    }
}
