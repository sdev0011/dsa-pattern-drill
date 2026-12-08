package drill.p04_binary_search.s2_answer;

import java.util.*;
import drill.common.*;

/*
 * Aggressive Cows / lockers on a line  (Hard)
 * Pattern: Binary search  >  Search on the answer
 *
 * PROBLEM
 * positions are distinct, in any order (sort a copy first). Place k >= 2 lockers on k of
 * these positions so that the smallest gap between two placed lockers is as large as
 * possible. Return that gap.
 *
 * NOTE
 * Sorted positions. Place k lockers so the minimum gap is maximized. Search the gap. The
 * check places the next locker at the first position that is at least `gap` away.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  positions = {1, 2, 8, 4, 9}, k = 3
 *     Output: 3
 *
 *   Example 2
 *     Input:  positions = {1, 2, 3, 4, 7}, k = 3
 *     Output: 3
 *
 * CONSTRAINTS
 *   - 2 <= k <= positions.length <= 10^5
 *   - 0 <= positions[i] <= 10^9, all distinct
 *
 * Target: O(n log DIST) time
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
public class AggressiveCows {
    public int maxMinGap(int[] positions, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
