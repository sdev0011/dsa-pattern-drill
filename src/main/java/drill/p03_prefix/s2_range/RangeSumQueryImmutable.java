package drill.p03_prefix.s2_range;

import java.util.*;
import drill.common.*;

/*
 * Range Sum Query Immutable  (Easy)
 * Pattern: Prefix and difference  >  Built prefix for queries
 *
 * PROBLEM
 * Design a class that is built once from an integer array nums and then answers many
 * queries.
 *
 * RangeSumQueryImmutable(int[] nums) stores the data. sumRange(left, right) returns
 * nums[left] + nums[left + 1] + ... + nums[right], with both ends included. Each query
 * should run in O(1) after an O(n) setup.
 *
 * HINT
 * Many calls for the sum of [l, r] on a fixed array. Build once.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     new RangeSumQueryImmutable({-2, 0, 3, -5, 2, -1})
 *     sumRange(0, 2) -> 1
 *     sumRange(2, 5) -> -1
 *     sumRange(0, 5) -> -3
 *     Explanation: sumRange(0, 2) = -2 + 0 + 3 = 1, sumRange(2, 5) = 3 - 5 + 2 - 1 =
 *     -1, and sumRange(0, 5) adds everything to get -3.
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 10^4
 *   - -10^5 <= nums[i] <= 10^5
 *   - 0 <= left <= right < nums.length
 *   - at most 10^4 calls to sumRange
 *
 * Target: O(n) build, O(1) query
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
public class RangeSumQueryImmutable {
    public RangeSumQueryImmutable(int[] nums) {
        // TODO: initialise your fields
    }
    public int sumRange(int left, int right) {
        throw new UnsupportedOperationException("TODO");
    }
}
