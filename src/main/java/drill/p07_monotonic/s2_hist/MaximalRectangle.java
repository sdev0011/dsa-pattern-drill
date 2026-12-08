package drill.p07_monotonic.s2_hist;

import java.util.*;
import drill.common.*;

/*
 * Maximal Rectangle  (Hard)
 * Pattern: Monotonic stack and deque  >  Histogram rectangle
 *
 * Binary matrix. Largest rectangle of 1s. Build a histogram per row and reuse the previous
 * answer. If you restart heights from scratch each row you will still pass, slowly.
 *
 * CONTRACT
 * Binary matrix of '0' and '1'. Return the area of the largest rectangle containing only
 * '1'.
 *
 * Target: O(rows * cols) time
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
public class MaximalRectangle {
    public int maximalRectangle(char[][] matrix) {
        throw new UnsupportedOperationException("TODO");
    }
}
