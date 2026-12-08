package drill.p03_prefix.s2_range;

import java.util.*;
import drill.common.*;

/*
 * Range Sum Query Immutable  (Easy)
 * Pattern: Prefix and difference  >  Built prefix for queries
 *
 * PROBLEM
 * Constructor gets the array once. sumRange(left, right) returns the sum of
 * nums[left..right] inclusive, and is called many times.
 *
 * NOTE
 * Many calls for the sum of [l, r] on a fixed array. Build once.
 *
 * EXAMPLES
 *   Example 1
 *     new RangeSumQueryImmutable({-2, 0, 3, -5, 2, -1})
 *     sumRange(0, 2) -> 1
 *     sumRange(2, 5) -> -1
 *     sumRange(0, 5) -> -3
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
