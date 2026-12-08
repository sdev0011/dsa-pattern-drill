package drill.p04_binary_search.s2_answer;

import java.util.*;
import drill.common.*;

/*
 * Aggressive Cows / lockers on a line  (Hard)
 * Pattern: Binary search  >  Search on the answer
 *
 * Sorted positions. Place k lockers so the minimum gap is maximized. Search the gap. The
 * check places the next locker at the first position that is at least `gap` away.
 *
 * CONTRACT
 * positions are distinct, in any order (sort a copy first). Place k >= 2 lockers on k of
 * these positions so that the smallest gap between two placed lockers is as large as
 * possible. Return that gap.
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
