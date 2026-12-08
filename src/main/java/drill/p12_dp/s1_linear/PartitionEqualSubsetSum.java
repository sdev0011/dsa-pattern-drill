package drill.p12_dp.s1_linear;

import java.util.*;
import drill.common.*;

/*
 * Partition Equal Subset Sum  (Medium)
 * Pattern: Dynamic programming  >  Take or skip
 *
 * PROBLEM
 * Given an array of positive integers, return true if you can split it into two groups
 * (every element goes into exactly one group) with equal sums.
 *
 * HINT
 * Can the array split into two subsets with the same sum? That is a 0/1 knapsack for
 * capacity sum/2, and only when the total is even. Downward loop.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 5, 11, 5}
 *     Output: true
 *     Explanation: {1, 5, 5} and {11} both add up to 11.
 *
 *   Example 2
 *     Input:  nums = {1, 2, 3, 5}
 *     Output: false
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 200
 *   - 1 <= nums[i] <= 100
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
