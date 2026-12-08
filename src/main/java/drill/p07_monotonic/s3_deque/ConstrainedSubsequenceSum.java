package drill.p07_monotonic.s3_deque;

import java.util.*;
import drill.common.*;

/*
 * Constrained Subsequence Sum  (Hard)
 * Pattern: Monotonic stack and deque  >  Monotonic deque
 *
 * Like Jump Game VI with a stated k. If your solution sorts each window, stop and use the
 * deque.
 *
 * CONTRACT
 * Pick a non-empty subsequence such that every two consecutive picked indexes i < j satisfy
 * j - i <= k. Return the maximum sum.
 *
 * Target: O(n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Window sum at least k with positive values only. A deque is unnecessary; the shrink
 * window is simpler and you should say that.
 *   Which line of your code breaks?
 */
public class ConstrainedSubsequenceSum {
    public int constrainedSubsetSum(int[] nums, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
