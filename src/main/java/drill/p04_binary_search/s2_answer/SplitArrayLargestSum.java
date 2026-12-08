package drill.p04_binary_search.s2_answer;

import java.util.*;
import drill.common.*;

/*
 * Split Array Largest Sum  (Hard)
 * Pattern: Binary search  >  Search on the answer
 *
 * PROBLEM
 * Given an array of non-negative integers nums and an integer k, split nums into exactly k
 * non-empty contiguous parts.
 *
 * Among all ways to split, return the smallest possible value of the largest part sum.
 *
 * HINT
 * Split into m contiguous parts. Minimize the largest part sum. Same feasibility shape as
 * shipping. An O(n^2 m) DP exists; reject it when n is 1e5.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {7, 2, 5, 10, 8}, k = 2
 *     Output: 18
 *     Explanation: Split into [7, 2, 5] and [10, 8]. The larger sum is 18, and no
 *     split does better.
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
