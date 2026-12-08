package drill.p06_linked_list.s2_cycle;

import java.util.*;
import drill.common.*;

/*
 * Find the Duplicate Number  (Medium)
 * Pattern: Linked list  >  Fast and slow
 *
 * PROBLEM
 * You are given an array nums of n + 1 integers, each between 1 and n inclusive. Exactly
 * one value repeats (it may appear more than twice). Return that value.
 *
 * You must not modify nums (the tests check) and you must use O(1) extra memory. Hint:
 * treat each value as a pointer to the next index.
 *
 * HINT
 * Array of n + 1 ints, each in 1..n, one duplicate. O(1) extra memory and do not modify the
 * array. Treat the value as the next index. The duplicate is the cycle entrance.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 3, 4, 2, 2}
 *     Output: 2
 *     Explanation: 2 appears twice.
 *
 *   Example 2
 *     Input:  nums = {3, 1, 3, 4, 2}
 *     Output: 3
 *
 * CONSTRAINTS
 *   - 1 <= n <= 10^5
 *   - nums.length == n + 1
 *   - 1 <= nums[i] <= n
 *   - exactly one value repeats, possibly more than twice
 *
 * Target: O(n) time, O(1) extra
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * The list can contain a cycle and you need the length of the cycle, not the entrance.
 * After they meet, freeze one pointer and count the lap.
 *   Which line of your code breaks?
 */
public class FindTheDuplicateNumber {
    public int findDuplicate(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
