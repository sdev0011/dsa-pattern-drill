package drill.p12_dp.s2_seq;

import java.util.*;
import drill.common.*;

/*
 * Longest Increasing Subsequence  (Medium)
 * Pattern: Dynamic programming  >  Sequences and two strings
 *
 * PROBLEM
 * Return the length of the longest strictly increasing subsequence. n can be 100000 (one
 * test checks): the O(n^2) DP will time out.
 *
 * NOTE
 * Strict LIS length. If you only write the O(n^2) DP, also write the tails plus lower-bound
 * form and say which constraint forces it.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {10, 9, 2, 5, 3, 7, 101, 18}
 *     Output: 4
 *
 *   Example 2
 *     Input:  nums = {0, 1, 0, 3, 2, 3}
 *     Output: 4
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 10^5
 *   - -10^4 <= nums[i] <= 10^4
 *
 * Target: O(n log n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * You must return the subsequence, not its length. Parent pointers or a predecessor index,
 * then walk backward. The tails array still does not store the answer.
 *   Which line of your code breaks?
 */
public class LongestIncreasingSubsequence {
    public int lengthOfLIS(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
