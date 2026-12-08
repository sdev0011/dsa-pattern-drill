package drill.p01_two_pointers.s3_ksum;

import java.util.*;
import drill.common.*;

/*
 * 3Sum Closest  (Medium)
 * Pattern: Two pointers  >  k-sum after sorting
 *
 * PROBLEM
 * nums.length >= 3. Return the sum of three values (distinct indexes) whose sum is closest
 * to target. Exactly one closest sum exists.
 *
 * NOTE
 * Return the sum of three values closest to target, not the triplet. Same moves, track the
 * best absolute gap.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {-1, 2, 1, -4}, target = 1
 *     Output: 2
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
