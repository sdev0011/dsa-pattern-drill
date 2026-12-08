package drill.p04_binary_search.s2_answer;

import java.util.*;
import drill.common.*;

/*
 * Aggressive Cows / lockers on a line  (Hard)
 * Pattern: Binary search  >  Search on the answer
 *
 * PROBLEM
 * You are given distinct positions on a line (in any order) and a number k >= 2. Put k
 * lockers on k of those positions so that the smallest distance between any two lockers is
 * as large as possible.
 *
 * Return that largest possible minimum distance. (This is the classic "aggressive cows"
 * problem.)
 *
 * HINT
 * Sorted positions. Place k lockers so the minimum gap is maximized. Search the gap. The
 * check places the next locker at the first position that is at least `gap` away.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  positions = {1, 2, 8, 4, 9}, k = 3
 *     Output: 3
 *     Explanation: Sorted positions are 1, 2, 4, 8, 9. Place lockers at 1, 4 and 8:
 *     the gaps are 3 and 4, so the minimum is 3. No placement gets a minimum of 4.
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
