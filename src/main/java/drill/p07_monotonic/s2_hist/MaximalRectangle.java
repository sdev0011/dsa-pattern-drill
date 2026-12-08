package drill.p07_monotonic.s2_hist;

import java.util.*;
import drill.common.*;

/*
 * Maximal Rectangle  (Hard)
 * Pattern: Monotonic stack and deque  >  Histogram rectangle
 *
 * PROBLEM
 * Given a matrix of '0' and '1' characters, return the area of the largest rectangle that
 * contains only '1's.
 *
 * HINT
 * Binary matrix. Largest rectangle of 1s. Build a histogram per row and reuse the previous
 * answer. If you restart heights from scratch each row you will still pass, slowly.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  matrix = ["10100",
 *                        "10111",
 *                        "11111",
 *                        "10010"]
 *     Output: 6
 *     Explanation: Counting from 1, rows 2 and 3, columns 3 to 5 are all '1': a 2 x 3
 *     rectangle with area 6.
 *
 *   Example 2
 *     Input:  matrix = ["0"]
 *     Output: 0
 *
 * CONSTRAINTS
 *   - 1 <= rows, cols <= 200
 *   - matrix[i][j] is '0' or '1'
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
