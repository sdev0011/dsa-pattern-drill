package drill.p13_greedy.s2_reach;

import java.util.*;
import drill.common.*;

/*
 * Gas Station  (Medium)
 * Pattern: Greedy  >  Reach, jumps, and gas
 *
 * One circular route. Return the starting station index or -1. The tank-reset argument is
 * the whole proof. Do not simulate a start from every index.
 *
 * CONTRACT
 * Circular route. Station i gives gas[i]; driving from i to i + 1 costs cost[i]. Start with
 * an empty tank. Return the unique starting station that completes the loop, or -1.
 *
 * Target: O(n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Jumps have a score you want to maximize, not a count you want to minimize (Jump Game VI).
 * The reach integer is not enough. That is a deque.
 *   Which line of your code breaks?
 */
public class GasStation {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        throw new UnsupportedOperationException("TODO");
    }
}
