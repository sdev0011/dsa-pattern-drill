package drill.p04_binary_search.s1_bound;

import java.util.*;
import drill.common.*;

/*
 * Single Element in a Sorted Array  (Medium)
 * Pattern: Binary search  >  Boundary on an index
 *
 * PROBLEM
 * You are given a sorted array where every value appears exactly twice, except for one
 * value that appears once. Return that single value in O(log n) time and O(1) memory.
 *
 * HINT
 * Every value appears twice except one. Pairs start at even indexes before the single
 * element and at odd indexes after it. The predicate is whether the pair alignment is
 * already broken.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 1, 2, 3, 3, 4, 4, 8, 8}
 *     Output: 2
 *     Explanation: Every value is paired except 2.
 *
 *   Example 2
 *     Input:  nums = {3, 3, 7, 7, 10, 11, 11}
 *     Output: 10
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 10^5 (always odd)
 *   - 0 <= nums[i] <= 10^5
 *
 * Target: O(log n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Equals are allowed on both sides of a rotation, so a[mid] == a[hi] no longer tells you
 * which half is sorted. That is the rotated subpattern, not this one.
 *   Which line of your code breaks?
 */
public class SingleElementInSortedArray {
    public int singleNonDuplicate(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
