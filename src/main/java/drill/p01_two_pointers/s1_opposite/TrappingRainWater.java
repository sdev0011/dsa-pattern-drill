package drill.p01_two_pointers.s1_opposite;

import java.util.*;
import drill.common.*;

/*
 * Trapping Rain Water  (Hard)
 * Pattern: Two pointers  >  Opposite ends
 *
 * PROBLEM
 * You are given n non-negative integers describing an elevation map. Each bar has width 1
 * and height height[i].
 *
 * After it rains, water collects in the dips between taller bars. Return the total units of
 * water trapped.
 *
 * The water above any single position i equals min(tallest bar to its left, tallest bar to
 * its right) - height[i], or 0 if that is negative. Solve it with two pointers and O(1)
 * extra memory (the stack solution is a separate drill).
 *
 * HINT
 * Advance the side whose running max is smaller. Water at the pointer is that max minus
 * height. Do not use a stack for this pass.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  height = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}
 *     Output: 6
 *     Explanation: Water collects above indexes 2, 4, 5, 6 and 9: 1 + 1 + 2 + 1 + 1 =
 *     6 units.
 *
 *   Example 2
 *     Input:  height = {4, 2, 0, 3, 2, 5}
 *     Output: 9
 *
 * CONSTRAINTS
 *   - 0 <= height.length <= 2 * 10^4
 *   - 0 <= height[i] <= 10^5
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
public class TrappingRainWater {
    public int trap(int[] height) {
        throw new UnsupportedOperationException("TODO");
    }
}
