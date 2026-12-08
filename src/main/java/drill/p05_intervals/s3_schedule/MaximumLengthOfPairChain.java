package drill.p05_intervals.s3_schedule;

import java.util.*;
import drill.common.*;

/*
 * Maximum Length of Pair Chain  (Medium)
 * Pattern: Intervals  >  Schedule by earliest end
 *
 * PROBLEM
 * You are given pairs {a, b} with a < b. Pair (c, d) can follow pair (a, b) in a chain only
 * if b < c (strictly).
 *
 * You may use the pairs in any order and skip any of them. Return the length of the longest
 * possible chain.
 *
 * HINT
 * Pairs (a, b) with a < b. A chain needs b < next a, a strict gap. Sort by b. This is
 * activity selection with a stricter join.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  pairs = {{1, 2}, {2, 3}, {3, 4}}
 *     Output: 2
 *     Explanation: [1,2] -> [3,4] is a chain of 2. [2,3] cannot follow [1,2] because 2
 *     is not strictly less than 2.
 *
 *   Example 2
 *     Input:  pairs = {{1, 2}, {7, 8}, {4, 5}}
 *     Output: 3
 *
 * CONSTRAINTS
 *   - 1 <= pairs.length <= 1000
 *   - -1000 <= a < b <= 1000
 *
 * Target: O(n log n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Each taken interval produces a value, not a count of 1. Earliest-end is no longer
 * optimal. That is weighted interval scheduling: sort by end, binary search the previous
 * compatible, then DP.
 *   Which line of your code breaks?
 */
public class MaximumLengthOfPairChain {
    public int findLongestChain(int[][] pairs) {
        throw new UnsupportedOperationException("TODO");
    }
}
