package drill.p07_monotonic.s3_deque;

import java.util.*;
import drill.common.*;

/*
 * Shortest Subarray with Sum at Least K  (Hard)
 * Pattern: Monotonic stack and deque  >  Monotonic deque
 *
 * Values may be negative, so a shrink window is incorrect. Prefix plus an increasing deque.
 *
 * CONTRACT
 * Values may be negative, k >= 1. Return the length of the shortest non-empty subarray with
 * sum >= k, or -1.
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
public class ShortestSubarraySumAtLeastK {
    public int shortestSubarray(int[] nums, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
