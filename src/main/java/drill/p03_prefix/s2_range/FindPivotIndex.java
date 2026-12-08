package drill.p03_prefix.s2_range;

import java.util.*;
import drill.common.*;

/*
 * Find Pivot Index  (Easy)
 * Pattern: Prefix and difference  >  Built prefix for queries
 *
 * PROBLEM
 * Given an integer array nums, return the pivot index: the leftmost index where the sum of
 * all numbers strictly to its left equals the sum of all numbers strictly to its right.
 *
 * At the edges, the missing side counts as 0. If no such index exists, return -1.
 *
 * HINT
 * Index where the sum strictly left equals the sum strictly right. One prefix, check left
 * == total - left - a[i].
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 7, 3, 6, 5, 6}
 *     Output: 3
 *     Explanation: At index 3, the left side 1 + 7 + 3 = 11 and the right side 5 + 6 =
 *     11 are equal.
 *
 *   Example 2
 *     Input:  nums = {1, 2, 3}
 *     Output: -1
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 10^4
 *   - -1000 <= nums[i] <= 1000
 *
 * Target: O(n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Updates arrive between queries. A flat prefix is stale after the first write. Say Fenwick
 * or segment tree, and stop.
 *   Which line of your code breaks?
 */
public class FindPivotIndex {
    public int pivotIndex(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
