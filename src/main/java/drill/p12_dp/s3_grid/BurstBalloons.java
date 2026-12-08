package drill.p12_dp.s3_grid;

import java.util.*;
import drill.common.*;

/*
 * Burst Balloons  (Hard)
 * Pattern: Dynamic programming  >  Grid and interval DP
 *
 * Burst every balloon. Coins are left * balloon * right at the moment it bursts. Pad with
 * 1s. dp on the open interval. This is not the split-cost template with a different
 * function pasted in; the last burst is the split.
 *
 * CONTRACT
 * Burst every balloon. Bursting i earns left * nums[i] * right, where left and right are
 * its current neighbours (1 past either end). Return the maximum total.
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
