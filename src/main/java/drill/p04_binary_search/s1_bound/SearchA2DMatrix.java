package drill.p04_binary_search.s1_bound;

import java.util.*;
import drill.common.*;

/*
 * Search a 2D Matrix  (Medium)
 * Pattern: Binary search  >  Boundary on an index
 *
 * PROBLEM
 * Each row is sorted, and each row's first value is greater than the previous row's last
 * value. Return true if target is present. Treat it as one sorted array of rows * cols.
 *
 * NOTE
 * Rows are sorted and the first cell of each row is greater than the last cell of the
 * previous row. Treat it as one sorted array of rows * cols.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  matrix = {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}}, target = 3
 *     Output: true
 *
 *   Example 2
 *     Input:  matrix = {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}}, target = 13
 *     Output: false
 *
 * CONSTRAINTS
 *   - 1 <= rows, cols <= 100
 *   - -10^4 <= matrix[i][j], target <= 10^4
 *
 * Target: O(log (nm)) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Equals are allowed on both sides of a rotation, so a[mid] == a[hi] no longer tells you
 * which half is sorted. That is the rotated subpattern, not this one.
 *   Which line of your code breaks?
 */
public class SearchA2DMatrix {
    public boolean searchMatrix(int[][] matrix, int target) {
        throw new UnsupportedOperationException("TODO");
    }
}
