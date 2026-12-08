package drill.p04_binary_search.s2_answer;

import java.util.*;
import drill.common.*;

/*
 * Koko Eating Bananas  (Medium)
 * Pattern: Binary search  >  Search on the answer
 *
 * PROBLEM
 * Koko has piles of bananas, where piles[i] is the size of pile i, and h hours before the
 * guards return.
 *
 * Every hour she chooses one pile and eats up to speed bananas from it. If the pile has
 * fewer than speed bananas, she finishes it and waits for the rest of that hour. Return the
 * smallest integer speed that lets her eat every banana within h hours.
 *
 * HINT
 * Minimize the integer eating speed so the piles are finished within h hours. Hours for a
 * pile are ceil(pile / speed). Speed is what you binary search.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  piles = {3, 6, 7, 11}, h = 8
 *     Output: 4
 *     Explanation: At speed 4 the piles take 1 + 2 + 2 + 3 = 8 hours. At speed 3 they
 *     would take 1 + 2 + 3 + 4 = 10 hours, which is too many.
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
