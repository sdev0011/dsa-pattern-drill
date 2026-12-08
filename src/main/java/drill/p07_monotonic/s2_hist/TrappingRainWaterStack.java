package drill.p07_monotonic.s2_hist;

import java.util.*;
import drill.common.*;

/*
 * Trapping Rain Water, stack pass  (Hard)
 * Pattern: Monotonic stack and deque  >  Histogram rectangle
 *
 * PROBLEM
 * Same question as Trapping Rain Water, but solve it with a monotonic stack of decreasing
 * bars this time.
 *
 * NOTE
 * You already did this with two pointers. Do it again with a monotonic stack of decreasing
 * bars, as a second technique, and confirm both answers match on a case with an interior
 * valley.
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
 *   - 1 <= height.length <= 2 * 10^4
 *   - 0 <= height[i] <= 10^5
 *
 * Target: O(n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * The histogram is circular. A sentinel at the end is the wrong close. Run the linear
 * algorithm on a conceptual 2n copy and only accept rectangles that do not wrap past n, or
 * the area will use the same bar twice.
 *   Which line of your code breaks?
 */
public class TrappingRainWaterStack {
    public int trap(int[] height) {
        throw new UnsupportedOperationException("TODO");
    }
}
