package drill.p13_greedy.s3_exchange;

import java.util.*;
import drill.common.*;

/*
 * Car Fleet  (Medium)
 * Pattern: Greedy  >  Exchange argument
 *
 * PROBLEM
 * Cars drive toward target on one lane and cannot pass. position[i] are distinct, speed[i]
 * > 0. A car that catches a slower car ahead (at or before target) joins it and moves at
 * its speed. Return how many fleets arrive.
 *
 * NOTE
 * Cars going to the same target cannot pass. A faster car that would arrive earlier joins
 * the slower car in front. Sort by position. Count fleets.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  target = 12, position = {10, 8, 0, 5, 3}, speed = {2, 4, 1, 1, 3}
 *     Output: 3
 *
 *   Example 2
 *     Input:  target = 10, position = {3}, speed = {3}
 *     Output: 1
 *
 * CONSTRAINTS
 *   - 1 <= n <= 10^5
 *   - 0 < target <= 10^6
 *   - 0 <= position[i] < target, all distinct
 *   - 0 < speed[i] <= 10^6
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
public class CarFleet {
    public int carFleet(int target, int[] position, int[] speed) {
        throw new UnsupportedOperationException("TODO");
    }
}
