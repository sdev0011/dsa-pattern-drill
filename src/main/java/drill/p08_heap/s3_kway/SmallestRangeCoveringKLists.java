package drill.p08_heap.s3_kway;

import java.util.*;
import drill.common.*;

/*
 * Smallest Range Covering K Lists  (Hard)
 * Pattern: Heaps  >  K-way merge
 *
 * PROBLEM
 * Each list is sorted ascending. Return {a, b}, the smallest range containing at least one
 * value from every list. Smaller means smaller b - a; on a tie, smaller a.
 *
 * NOTE
 * Each list is sorted. Pick a window [L, R] that contains at least one value from every
 * list, minimize R - L. K-way merge while a counter tracks how many lists are present;
 * shrink the left side of the included prefix.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = [[4, 10, 15, 24, 26], [0, 9, 12, 20], [5, 18, 22, 30]]
 *     Output: {20, 24}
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
