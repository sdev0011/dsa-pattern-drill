package drill.p01_two_pointers.s1_opposite;

import java.util.*;
import drill.common.*;

/*
 * Trapping Rain Water  (Hard)
 * Pattern: Two pointers  >  Opposite ends
 *
 * PROBLEM
 * height[i] is the bar height at i, each bar width 1. Return the units of water trapped
 * after rain. Use two pointers (the stack version is a separate drill).
 *
 * NOTE
 * Advance the side whose running max is smaller. Water at the pointer is that max minus
 * height. Do not use a stack for this pass.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  height = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}
 *     Output: 6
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
