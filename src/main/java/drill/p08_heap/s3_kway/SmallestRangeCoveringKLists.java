package drill.p08_heap.s3_kway;

import java.util.*;
import drill.common.*;

/*
 * Smallest Range Covering K Lists  (Hard)
 * Pattern: Heaps  >  K-way merge
 *
 * PROBLEM
 * You have k lists of integers, each sorted in ascending order. Find the smallest range [a,
 * b] that includes at least one number from every list.
 *
 * Range [a, b] is smaller than [c, d] if b - a < d - c, or if they have the same length and
 * a < c. Return {a, b}.
 *
 * HINT
 * Each list is sorted. Pick a window [L, R] that contains at least one value from every
 * list, minimize R - L. K-way merge while a counter tracks how many lists are present;
 * shrink the left side of the included prefix.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = [[4, 10, 15, 24, 26], [0, 9, 12, 20], [5, 18, 22, 30]]
 *     Output: {20, 24}
 *     Explanation: [20, 24] contains 24 from the first list, 20 from the second and 22
 *     from the third. No narrower range covers all three lists.
 *
 *   Example 2
 *     Input:  nums = [[1, 2, 3], [1, 2, 3], [1, 2, 3]]
 *     Output: {1, 1}
 *
 * CONSTRAINTS
 *   - 1 <= nums.size() <= 3500
 *   - 1 <= nums.get(i).size() <= 50
 *   - -10^5 <= value <= 10^5
 *
 * Target: O(n log k) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * The lists are not sorted. A heap does not fix that. Sort each list first and say the
 * extra cost.
 *   Which line of your code breaks?
 */
public class SmallestRangeCoveringKLists {
    public int[] smallestRange(List<List<Integer>> nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
