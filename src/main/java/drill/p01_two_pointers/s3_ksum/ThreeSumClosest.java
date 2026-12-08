package drill.p01_two_pointers.s3_ksum;

import java.util.*;
import drill.common.*;

/*
 * 3Sum Closest  (Medium)
 * Pattern: Two pointers  >  k-sum after sorting
 *
 * PROBLEM
 * Given an integer array nums of length at least 3 and an integer target, choose three
 * values at different indexes so that their sum is as close as possible to target.
 *
 * Return that sum (not the three values). You may assume exactly one sum is the closest.
 *
 * HINT
 * Return the sum of three values closest to target, not the triplet. Same moves, track the
 * best absolute gap.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {-1, 2, 1, -4}, target = 1
 *     Output: 2
 *     Explanation: The best choice is -1 + 2 + 1 = 2, which is 1 away from the target
 *     1. No other triple gets closer.
 *
 *   Example 2
 *     Input:  nums = {0, 0, 0}, target = 1
 *     Output: 0
 *
 * CONSTRAINTS
 *   - 3 <= nums.length <= 500
 *   - -1000 <= nums[i] <= 1000
 *   - -10^4 <= target <= 10^4
 *
 * Target: O(n^2) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Count pairs with sum less than target instead of listing them. The inner loop becomes a
 * count of (r - l), then you move only one side.
 *   Which line of your code breaks?
 */
public class ThreeSumClosest {
    public int threeSumClosest(int[] nums, int target) {
        throw new UnsupportedOperationException("TODO");
    }
}
