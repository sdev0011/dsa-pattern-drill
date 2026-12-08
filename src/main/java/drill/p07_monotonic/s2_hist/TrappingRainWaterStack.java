package drill.p07_monotonic.s2_hist;

import java.util.*;
import drill.common.*;

/*
 * Trapping Rain Water, stack pass  (Hard)
 * Pattern: Monotonic stack and deque  >  Histogram rectangle
 *
 * You already did this with two pointers. Do it again with a monotonic stack of decreasing
 * bars, as a second technique, and confirm both answers match on a case with an interior
 * valley.
 *
 * CONTRACT
 * Same question as Trapping Rain Water, but solve it with a monotonic stack of decreasing
 * bars this time.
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
