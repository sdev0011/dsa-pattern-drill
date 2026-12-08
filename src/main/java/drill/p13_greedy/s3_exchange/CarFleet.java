package drill.p13_greedy.s3_exchange;

import java.util.*;
import drill.common.*;

/*
 * Car Fleet  (Medium)
 * Pattern: Greedy  >  Exchange argument
 *
 * Cars going to the same target cannot pass. A faster car that would arrive earlier joins
 * the slower car in front. Sort by position. Count fleets.
 *
 * CONTRACT
 * Cars drive toward target on one lane and cannot pass. position[i] are distinct, speed[i]
 * > 0. A car that catches a slower car ahead (at or before target) joins it and moves at
 * its speed. Return how many fleets arrive.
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
