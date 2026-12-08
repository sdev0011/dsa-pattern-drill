package drill.p03_prefix.s1_hash;

import java.util.*;
import drill.common.*;

/*
 * Contiguous Array  (Medium)
 * Pattern: Prefix and difference  >  Prefix plus hashmap
 *
 * PROBLEM
 * Given a binary array nums (only 0s and 1s), return the length of the longest contiguous
 * subarray that contains the same number of 0s and 1s.
 *
 * HINT
 * 0/1 array. Longest subarray with an equal number of 0s and 1s. Map one of the values to
 * -1.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {0, 1}
 *     Output: 2
 *     Explanation: [0, 1] has one 0 and one 1, so the answer is 2.
 *
 *   Example 2
 *     Input:  nums = {0, 1, 0}
 *     Output: 2
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 10^5
 *   - nums[i] is 0 or 1
 *
 * Target: O(n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * All values are positive and you want the shortest subarray with sum >= k. Drop the map;
 * use a shrink window.
 *   Which line of your code breaks?
 */
public class ContiguousArray {
    public int findMaxLength(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
