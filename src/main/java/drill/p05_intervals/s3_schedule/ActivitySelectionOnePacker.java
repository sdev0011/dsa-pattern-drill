package drill.p05_intervals.s3_schedule;

import java.util.*;
import drill.common.*;

/*
 * Activity selection, one packer  (Medium)
 * Pattern: Intervals  >  Schedule by earliest end
 *
 * PROBLEM
 * orders[i] = {start, end}, half-open [start, end). One packer handles one order at a time,
 * no pausing; an order starting exactly when the previous one ends is fine. Return the
 * maximum number of orders.
 *
 * NOTE
 * Orders occupy [start, end). One packer, no preemption. Maximum number of orders. Sort by
 * end. If the weight of an order mattered, this greedy would be wrong.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  orders = {{1, 4}, {3, 5}, {0, 6}, {5, 7}, {8, 9}}
 *     Output: 3
 *
 *   Example 2
 *     Input:  orders = {{1, 10}, {2, 3}, {3, 4}, {4, 5}}
 *     Output: 3
 *
 * CONSTRAINTS
 *   - 0 <= orders.length <= 10^5
 *   - 0 <= start < end <= 10^9
 *
 * Target: O(n log n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Each taken interval produces a value, not a count of 1. Earliest-end is no longer
 * optimal. That is weighted interval scheduling: sort by end, binary search the previous
 * compatible, then DP.
 *   Which line of your code breaks?
 */
public class ActivitySelectionOnePacker {
    public int maxOrders(int[][] orders) {
        throw new UnsupportedOperationException("TODO");
    }
}
