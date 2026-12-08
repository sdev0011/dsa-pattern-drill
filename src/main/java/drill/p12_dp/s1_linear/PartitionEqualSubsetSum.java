package drill.p12_dp.s1_linear;

import java.util.*;
import drill.common.*;

/*
 * Partition Equal Subset Sum  (Medium)
 * Pattern: Dynamic programming  >  Take or skip
 *
 * Can the array split into two subsets with the same sum? That is a 0/1 knapsack for
 * capacity sum/2, and only when the total is even. Downward loop.
 *
 * CONTRACT
 * Positive ints. Return true if the array splits into two subsets with equal sums.
 *
 * Target: O(n * sum/2) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Houses are in a circle. Run the linear robber twice: exclude the last house, exclude the
 * first, take the max. Do not try to add a circular bit to the same array in one pass.
 *   Which line of your code breaks?
 */
public class PartitionEqualSubsetSum {
    public boolean canPartition(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
