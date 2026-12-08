package drill.p04_binary_search.s2_answer;

import java.util.*;
import drill.common.*;

/*
 * Split Array Largest Sum  (Hard)
 * Pattern: Binary search  >  Search on the answer
 *
 * PROBLEM
 * Values are >= 0. Split nums into k non-empty contiguous parts. Return the minimum
 * possible value of the largest part sum. n can be 1e5, so no O(n^2 k) DP.
 *
 * NOTE
 * Split into m contiguous parts. Minimize the largest part sum. Same feasibility shape as
 * shipping. An O(n^2 m) DP exists; reject it when n is 1e5.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {7, 2, 5, 10, 8}, k = 2
 *     Output: 18
 *
 *   Example 2
 *     Input:  nums = {1, 2, 3, 4, 5}, k = 2
 *     Output: 9
 *
 * CONSTRAINTS
 *   - 1 <= k <= nums.length <= 10^5
 *   - 0 <= nums[i]
 *   - sum(nums) <= 2^31 - 1
 *
 * Target: O(n log SUM) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * The feasibility check is no longer monotonic. Binary search is invalid; say so before
 * writing code.
 *   Which line of your code breaks?
 */
public class SplitArrayLargestSum {
    public int splitArray(int[] nums, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
