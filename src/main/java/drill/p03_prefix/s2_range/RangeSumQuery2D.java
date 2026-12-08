package drill.p03_prefix.s2_range;

import java.util.*;
import drill.common.*;

/*
 * Range Sum Query 2D Immutable  (Medium)
 * Pattern: Prefix and difference  >  Built prefix for queries
 *
 * PROBLEM
 * Constructor gets the matrix once. sumRegion(r1, c1, r2, c2) returns the sum of the
 * rectangle with top-left (r1, c1) and bottom-right (r2, c2), inclusive. Many queries.
 *
 * NOTE
 * Same idea on a matrix. prefix[r + 1][c + 1] includes the rectangle from (0,0). Subtract
 * the two overhangs and add back the double-subtracted corner.
 *
 * EXAMPLES
 *   Example 1
 *     matrix = {{3, 0, 1, 4, 2}, {5, 6, 3, 2, 1}, {1, 2, 0, 1, 5}, {4, 1, 0, 1, 7}, {1, 0, 3, 0, 5}}
 *     sumRegion(2, 1, 4, 3) -> 8
 *     sumRegion(1, 1, 2, 2) -> 11
 *     sumRegion(1, 2, 2, 4) -> 12
 *
 * CONSTRAINTS
 *   - 1 <= rows, cols <= 200
 *   - -10^4 <= matrix[i][j] <= 10^4
 *   - 0 <= r1 <= r2 < rows, 0 <= c1 <= c2 < cols
 *   - at most 10^4 calls to sumRegion
 *
 * Target: O(nm) build, O(1) query
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Updates arrive between queries. A flat prefix is stale after the first write. Say Fenwick
 * or segment tree, and stop.
 *   Which line of your code breaks?
 */
public class RangeSumQuery2D {
    public RangeSumQuery2D(int[][] matrix) {
        // TODO: initialise your fields
    }
    public int sumRegion(int r1, int c1, int r2, int c2) {
        throw new UnsupportedOperationException("TODO");
    }
}
