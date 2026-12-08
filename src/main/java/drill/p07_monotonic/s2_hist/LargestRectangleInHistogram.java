package drill.p07_monotonic.s2_hist;

import java.util.*;
import drill.common.*;

/*
 * Largest Rectangle in Histogram  (Hard)
 * Pattern: Monotonic stack and deque  >  Histogram rectangle
 *
 * PROBLEM
 * heights are bar heights, width 1 each. Return the area of the largest rectangle under
 * them. Do not modify the input array (the tests check).
 *
 * NOTE
 * Heights of adjacent bars. Largest rectangle that fits under them. Use the sentinel form.
 * Do not mutate the caller's array if a later part still needs it.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  heights = {2, 1, 5, 6, 2, 3}
 *     Output: 10   (bars 5 and 6, width 2, height 5)
 *
 *   Example 2
 *     Input:  heights = {2, 4}
 *     Output: 4
 *
 * CONSTRAINTS
 *   - 1 <= heights.length <= 10^5
 *   - 0 <= heights[i] <= 10^4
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
public class LargestRectangleInHistogram {
    public int largestRectangleArea(int[] heights) {
        throw new UnsupportedOperationException("TODO");
    }
}
