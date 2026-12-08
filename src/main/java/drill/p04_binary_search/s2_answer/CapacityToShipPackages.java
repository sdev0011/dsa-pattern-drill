package drill.p04_binary_search.s2_answer;

import java.util.*;
import drill.common.*;

/*
 * Capacity To Ship Packages  (Medium)
 * Pattern: Binary search  >  Search on the answer
 *
 * PROBLEM
 * Packages must be shipped in the given order. weights[i] is the weight of package i. Each
 * day the ship takes the next contiguous run of packages, and the total weight loaded that
 * day may not exceed the ship's capacity.
 *
 * Return the smallest capacity that ships every package within days days.
 *
 * HINT
 * Packages stay in order. Minimize capacity so they ship within D days. The check is a
 * greedy day counter.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  weights = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, days = 5
 *     Output: 15
 *     Explanation: With capacity 15 the days are [1..5], [6,7], [8], [9], [10]: 5
 *     days. Capacity 14 would need 6 days.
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
