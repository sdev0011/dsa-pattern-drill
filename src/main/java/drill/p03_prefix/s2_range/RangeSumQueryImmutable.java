package drill.p03_prefix.s2_range;

import java.util.*;
import drill.common.*;

/*
 * Range Sum Query Immutable  (Easy)
 * Pattern: Prefix and difference  >  Built prefix for queries
 *
 * Many calls for the sum of [l, r] on a fixed array. Build once.
 *
 * CONTRACT
 * Constructor gets the array once. sumRange(left, right) returns the sum of
 * nums[left..right] inclusive, and is called many times.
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
