package drill.p03_prefix.s2_range;

import java.util.*;
import drill.common.*;

/*
 * Find Pivot Index  (Easy)
 * Pattern: Prefix and difference  >  Built prefix for queries
 *
 * Index where the sum strictly left equals the sum strictly right. One prefix, check left
 * == total - left - a[i].
 *
 * CONTRACT
 * Return the leftmost index where the sum strictly left equals the sum strictly right, or
 * -1.
 *
 * Target: O(n) time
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
public class FindPivotIndex {
    public int pivotIndex(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
