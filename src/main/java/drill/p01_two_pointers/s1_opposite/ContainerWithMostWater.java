package drill.p01_two_pointers.s1_opposite;

import java.util.*;
import drill.common.*;

/*
 * Container With Most Water  (Medium)
 * Pattern: Two pointers  >  Opposite ends
 *
 * PROBLEM
 * height[i] is a vertical line at x = i. Return the largest min(height[l], height[r]) * (r
 * - l).
 *
 * NOTE
 * Heights on a line. Maximize min(h[l], h[r]) * (r - l). Advance the shorter side and say
 * why the other side cannot be discarded.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  height = {1, 8, 6, 2, 5, 4, 8, 3, 7}
 *     Output: 49
 *
 *   Example 2
 *     Input:  height = {1, 1}
 *     Output: 1
 *
 * CONSTRAINTS
 *   - 2 <= height.length <= 10^5
 *   - 0 <= height[i] <= 10^4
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
public class ContainerWithMostWater {
    public int maxArea(int[] height) {
        throw new UnsupportedOperationException("TODO");
    }
}
