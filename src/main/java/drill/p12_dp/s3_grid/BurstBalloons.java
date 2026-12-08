package drill.p12_dp.s3_grid;

import java.util.*;
import drill.common.*;

/*
 * Burst Balloons  (Hard)
 * Pattern: Dynamic programming  >  Grid and interval DP
 *
 * PROBLEM
 * Burst every balloon. Bursting i earns left * nums[i] * right, where left and right are
 * its current neighbours (1 past either end). Return the maximum total.
 *
 * NOTE
 * Burst every balloon. Coins are left * balloon * right at the moment it bursts. Pad with
 * 1s. dp on the open interval. This is not the split-cost template with a different
 * function pasted in; the last burst is the split.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {3, 1, 5, 8}
 *     Output: 167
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
