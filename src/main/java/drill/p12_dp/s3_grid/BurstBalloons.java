package drill.p12_dp.s3_grid;

import java.util.*;
import drill.common.*;

/*
 * Burst Balloons  (Hard)
 * Pattern: Dynamic programming  >  Grid and interval DP
 *
 * PROBLEM
 * There are n balloons in a row, each with a number. When you burst balloon i you earn left
 * * nums[i] * right, where left and right are the numbers of its current neighbours. A
 * missing neighbour (past either end) counts as 1. After a burst, its two neighbours become
 * adjacent.
 *
 * Burst every balloon and return the maximum total you can earn.
 *
 * HINT
 * Burst every balloon. Coins are left * balloon * right at the moment it bursts. Pad with
 * 1s. dp on the open interval. This is not the split-cost template with a different
 * function pasted in; the last burst is the split.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {3, 1, 5, 8}
 *     Output: 167
 *     Explanation: Burst 1, then 5, then 3, then 8: 3*1*5 + 3*5*8 + 1*3*8 + 1*8*1 = 15
 *     + 120 + 24 + 8 = 167.
 *
 *   Example 2
 *     Input:  nums = {1, 5}
 *     Output: 10
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 300
 *   - 0 <= nums[i] <= 100
 *
 * Target: O(n^3) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * The grid path may move in all four directions. Left/top DP is wrong. That is a shortest
 * path on a graph.
 *   Which line of your code breaks?
 */
public class BurstBalloons {
    public int maxCoins(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
