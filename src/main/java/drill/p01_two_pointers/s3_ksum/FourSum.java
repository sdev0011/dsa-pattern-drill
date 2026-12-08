package drill.p01_two_pointers.s3_ksum;

import java.util.*;
import drill.common.*;

/*
 * 4Sum  (Medium)
 * Pattern: Two pointers  >  k-sum after sorting
 *
 * Unique quadruplets that sum to target. One extra outer loop around 3Sum. Skip duplicates
 * on every index.
 *
 * CONTRACT
 * Return every unique quadruplet of values (distinct indexes) summing to target. Any order.
 * Values go up to 1e9: the sum of four of them overflows int.
 *
 * Target: O(n^3) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Count pairs with sum less than target instead of listing them. The inner loop becomes a
 * count of (r - l), then you move only one side.
 *   Which line of your code breaks?
 */
public class FourSum {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        throw new UnsupportedOperationException("TODO");
    }
}
