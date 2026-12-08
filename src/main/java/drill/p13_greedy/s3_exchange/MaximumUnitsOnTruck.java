package drill.p13_greedy.s3_exchange;

import java.util.*;
import drill.common.*;

/*
 * Maximum Units on a Truck  (Easy)
 * Pattern: Greedy  >  Exchange argument
 *
 * PROBLEM
 * Each boxTypes[i] = {boxCount, unitsPerBox}. A truck can carry at most truckSize boxes of
 * any types. Return the largest number of units you can load.
 *
 * HINT
 * Boxes have a count and units per box. The truck holds a limited number of boxes. Take the
 * highest units per box first. Say the swap: exchanging a poorer box for a richer one never
 * hurts.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  boxTypes = {{1, 3}, {2, 2}, {3, 1}}, truckSize = 4
 *     Output: 8
 *     Explanation: Take 1 box of 3 units, 2 boxes of 2 units and 1 box of 1 unit: 3 +
 *     4 + 1 = 8.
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
