package drill.p13_greedy.s2_reach;

import java.util.*;
import drill.common.*;

/*
 * Gas Station  (Medium)
 * Pattern: Greedy  >  Reach, jumps, and gas
 *
 * PROBLEM
 * Circular route. Station i gives gas[i]; driving from i to i + 1 costs cost[i]. Start with
 * an empty tank. Return the unique starting station that completes the loop, or -1.
 *
 * NOTE
 * One circular route. Return the starting station index or -1. The tank-reset argument is
 * the whole proof. Do not simulate a start from every index.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  gas = {1, 2, 3, 4, 5}, cost = {3, 4, 5, 1, 2}
 *     Output: 3
 *
 *   Example 2
 *     Input:  gas = {2, 3, 4}, cost = {3, 4, 3}
 *     Output: -1
 *
 * CONSTRAINTS
 *   - 1 <= gas.length == cost.length <= 10^5
 *   - 0 <= gas[i], cost[i] <= 10^4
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
