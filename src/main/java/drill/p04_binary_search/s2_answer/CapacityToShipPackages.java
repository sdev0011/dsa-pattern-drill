package drill.p04_binary_search.s2_answer;

import java.util.*;
import drill.common.*;

/*
 * Capacity To Ship Packages  (Medium)
 * Pattern: Binary search  >  Search on the answer
 *
 * PROBLEM
 * Packages ship in the given order. Each day the ship carries a contiguous run whose total
 * weight is at most its capacity. Return the minimum capacity that ships everything within
 * `days` days.
 *
 * NOTE
 * Packages stay in order. Minimize capacity so they ship within D days. The check is a
 * greedy day counter.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  weights = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, days = 5
 *     Output: 15
 *
 *   Example 2
 *     Input:  weights = {3, 2, 2, 4, 1, 4}, days = 3
 *     Output: 6
 *
 * CONSTRAINTS
 *   - 1 <= days <= weights.length <= 5 * 10^4
 *   - 1 <= weights[i] <= 500
 *
 * Target: O(n log SUM) time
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
public class CapacityToShipPackages {
    public int shipWithinDays(int[] weights, int days) {
        throw new UnsupportedOperationException("TODO");
    }
}
