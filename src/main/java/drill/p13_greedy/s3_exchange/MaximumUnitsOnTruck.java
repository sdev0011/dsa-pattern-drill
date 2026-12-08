package drill.p13_greedy.s3_exchange;

import java.util.*;
import drill.common.*;

/*
 * Maximum Units on a Truck  (Easy)
 * Pattern: Greedy  >  Exchange argument
 *
 * PROBLEM
 * boxTypes[i] = {boxCount, unitsPerBox}. The truck holds at most truckSize boxes. Return
 * the maximum units.
 *
 * NOTE
 * Boxes have a count and units per box. The truck holds a limited number of boxes. Take the
 * highest units per box first. Say the swap: exchanging a poorer box for a richer one never
 * hurts.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  boxTypes = {{1, 3}, {2, 2}, {3, 1}}, truckSize = 4
 *     Output: 8
 *
 *   Example 2
 *     Input:  boxTypes = {{5, 10}, {2, 5}, {4, 7}, {3, 9}}, truckSize = 10
 *     Output: 91
 *
 * CONSTRAINTS
 *   - 1 <= boxTypes.length <= 1000
 *   - 1 <= boxCount, unitsPerBox <= 1000
 *   - 1 <= truckSize <= 10^6
 *
 * Target: O(n log n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * The objective is the ratio of two sums you both control (hire k workers). A single sort
 * no longer closes it. That went to two heaps.
 *   Which line of your code breaks?
 */
public class MaximumUnitsOnTruck {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        throw new UnsupportedOperationException("TODO");
    }
}
