package drill.p13_greedy.s3_exchange;

import java.util.*;
import drill.common.*;

/*
 * Car Fleet  (Medium)
 * Pattern: Greedy  >  Exchange argument
 *
 * PROBLEM
 * Cars drive toward the same target on a one-lane road. Car i starts at position[i] with
 * speed[i]. A car can never pass the car ahead; when it catches up, the two drive together
 * at the slower speed and count as one fleet. Catching up exactly at the target still
 * counts.
 *
 * Return the number of fleets that arrive at the target.
 *
 * HINT
 * Cars going to the same target cannot pass. A faster car that would arrive earlier joins
 * the slower car in front. Sort by position. Count fleets.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  target = 12, position = {10, 8, 0, 5, 3}, speed = {2, 4, 1, 1, 3}
 *     Output: 3
 *     Explanation: The cars at 10 and 8 meet at the target. The cars at 5 and 3 meet
 *     before it. The car at 0 arrives alone. 3 fleets.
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
