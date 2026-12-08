package drill.p07_monotonic.s1_next;

import java.util.*;
import drill.common.*;

/*
 * Online Stock Span  (Medium)
 * Pattern: Monotonic stack and deque  >  Next greater or smaller
 *
 * Price today spans backward while prices are less or equal. This is previous-greater-or-
 * equal, maintained across calls. One stack lives on the object.
 *
 * CONTRACT
 * next(price) returns today's span: the number of consecutive days, ending today and going
 * backward, whose price is <= today's price. O(1) amortized per call.
 *
 * Target: O(1) amortized per call
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * You need the sum of subarray minimums. The nearest strictly-smaller indexes on both sides
 * give the span where i is the minimum. Watch duplicates: one side strict, the other side
 * lenient, or you double-count equal mins.
 *   Which line of your code breaks?
 */
public class OnlineStockSpan {
    public int next(int price) {
        throw new UnsupportedOperationException("TODO");
    }
}
