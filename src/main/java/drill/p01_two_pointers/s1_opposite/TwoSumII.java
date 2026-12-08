package drill.p01_two_pointers.s1_opposite;

import java.util.*;
import drill.common.*;

/*
 * Two Sum II  (Easy)
 * Pattern: Two pointers  >  Opposite ends
 *
 * PROBLEM
 * You are given an integer array numbers that is already sorted in non-decreasing order,
 * and an integer target.
 *
 * Find two different positions i and j (i < j) such that numbers[i] + numbers[j] == target,
 * and return them as {i + 1, j + 1}: the answer uses 1-based positions, so the first
 * element is position 1.
 *
 * There is always exactly one valid pair. You may not use the same element twice, and you
 * should use only a constant amount of extra memory (no HashMap).
 *
 * HINT
 * Sorted ints. Return the 1-based index pair that sums to target. Constant extra memory.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  numbers = {2, 7, 11, 15}, target = 9
 *     Output: {1, 2}
 *     Explanation: 2 + 7 = 9. The values sit at 0-based indexes 0 and 1, so the
 *     1-based answer is {1, 2}.
 *
 *   Example 2
 *     Input:  numbers = {2, 3, 4}, target = 6
 *     Output: {1, 3}
 *
 * CONSTRAINTS
 *   - 2 <= numbers.length <= 3 * 10^4
 *   - -1000 <= numbers[i] <= 1000
 *   - numbers is sorted in non-decreasing order
 *   - exactly one answer exists
 *
 * Target: O(n) time, O(1) extra
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Drop the sorted guarantee. The opposite-ends template is no longer valid; say which
 * pattern replaces it.
 *   Which line of your code breaks?
 */
public class TwoSumII {
    public int[] twoSum(int[] numbers, int target) {
        throw new UnsupportedOperationException("TODO");
    }
}
