package drill.p01_two_pointers.s1_opposite;

import java.util.*;
import drill.common.*;

/*
 * Container With Most Water  (Medium)
 * Pattern: Two pointers  >  Opposite ends
 *
 * PROBLEM
 * You are given an array height of n non-negative integers. Picture a vertical line at
 * every index i, drawn from (i, 0) up to (i, height[i]).
 *
 * Choose two of these lines. Together with the x-axis they form a container. The water it
 * holds is limited by the shorter line, so the amount is min(height[l], height[r]) * (r -
 * l).
 *
 * Return the maximum amount of water any pair of lines can hold. You may not tilt the
 * container.
 *
 * HINT
 * Heights on a line. Maximize min(h[l], h[r]) * (r - l). Advance the shorter side and say
 * why the other side cannot be discarded.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  height = {1, 8, 6, 2, 5, 4, 8, 3, 7}
 *     Output: 49
 *     Explanation: Choose the lines at index 1 (height 8) and index 8 (height 7). The
 *     shorter one is 7 and they are 7 apart, so 7 * 7 = 49.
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
