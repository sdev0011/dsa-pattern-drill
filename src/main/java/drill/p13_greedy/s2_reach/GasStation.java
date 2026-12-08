package drill.p13_greedy.s2_reach;

import java.util.*;
import drill.common.*;

/*
 * Gas Station  (Medium)
 * Pattern: Greedy  >  Reach, jumps, and gas
 *
 * PROBLEM
 * Gas stations stand in a circle. Station i gives you gas[i] units of fuel, and driving
 * from station i to station i + 1 costs cost[i] units. Your tank starts empty and has no
 * size limit.
 *
 * Return the index of the station from which you can drive all the way round once, or -1 if
 * no station works. If an answer exists, it is unique.
 *
 * HINT
 * One circular route. Return the starting station index or -1. The tank-reset argument is
 * the whole proof. Do not simulate a start from every index.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  gas = {1, 2, 3, 4, 5}, cost = {3, 4, 5, 1, 2}
 *     Output: 3
 *     Explanation: Starting at station 3 the tank never goes negative during the whole
 *     loop.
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
