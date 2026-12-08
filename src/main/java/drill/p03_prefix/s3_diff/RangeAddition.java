package drill.p03_prefix.s3_diff;

import java.util.*;
import drill.common.*;

/*
 * Range Addition  (Medium)
 * Pattern: Prefix and difference  >  Difference array
 *
 * PROBLEM
 * You start with an array of length zeros. Each update {l, r, v} adds v to every position
 * from index l to index r, inclusive.
 *
 * Apply all updates and return the final array. Both the array and the number of updates
 * can be large, so do not loop over each range one cell at a time.
 *
 * HINT
 * Start from a zero array of length n. Apply inclusive range adds. Return the array. n and
 * the update count can both be large, so do not loop each range.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  length = 5, updates = {{1, 3, 2}, {2, 4, 3}, {0, 2, -2}}
 *     Output: {-2, 0, 3, 5, 3}
 *     Explanation: After {1,3,+2}: [0,2,2,2,0]. After {2,4,+3}: [0,2,5,5,3]. After
 *     {0,2,-2}: [-2,0,3,5,3].
 *
 *   Example 2
 *     Input:  length = 3, updates = {{2, 2, 4}}
 *     Output: {0, 0, 4}
 *
 * CONSTRAINTS
 *   - 1 <= length <= 10^5
 *   - 0 <= updates.length <= 10^4
 *   - 0 <= l <= r < length
 *   - -1000 <= v <= 1000
 *
 * Target: O(n + updates) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * You need the array after every prefix of the update list, online. One difference array no
 * longer answers that; apply updates in order or use a tree.
 *   Which line of your code breaks?
 */
public class RangeAddition {
    public int[] getModifiedArray(int length, int[][] updates) {
        throw new UnsupportedOperationException("TODO");
    }
}
