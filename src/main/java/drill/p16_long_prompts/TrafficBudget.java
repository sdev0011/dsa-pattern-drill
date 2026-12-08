package drill.p16_long_prompts;

import java.util.*;
import drill.common.*;

/*
 * Traffic budget  (Google-style, Hard)
 * Long prompt: more than one pattern hides in this paragraph.
 *
 * A service has n one-minute buckets, n up to 100,000, all starting at load 0. You are
 * given m planned shifts. Each shift adds a signed 64-bit delta to every bucket in an
 * inclusive range [L, R]. After every shift has been applied, on-call wants two numbers for
 * a capacity policy. First, given a candidate capacity C, the total overflow is the sum
 * over buckets of max(0, load[i] - C). Second, given a budget B, what is the smallest non-
 * negative C such that the total overflow is at most B? Overflow only falls as C grows. You
 * do not need the answer after every prefix of the shift list; a follow-up will ask for
 * that, and you should say what changes. Deltas and bucket loads need 64-bit integers.
 *
 * WHAT TO IMPLEMENT
 * Buckets 0 to n - 1 all start at load 0. Each shift {L, R, delta} adds delta to every
 * bucket from L to R inclusive. Use long arithmetic.
 *
 * loads(n, shifts) returns every bucket's final load, without looping over each range.
 * overflow(load, c) returns the sum of max(0, load[i] - c) over all buckets.
 * minCapacity(load, budget) returns the smallest c >= 0 with overflow(load, c) <= budget.
 *
 * EXAMPLES
 *   Example 1
 *     load = loads(5, {{0, 2, 5}, {1, 4, 3}, {3, 3, -1}}) -> {5, 8, 8, 2, 3}
 *     overflow(load, 4)    -> 9
 *     minCapacity(load, 2) -> 7
 *     minCapacity(load, 0) -> 8
 *     Explanation: The shifts produce loads 5, 8, 8, 2, 3. With c = 4 the overflow is
 *     1 + 4 + 4 = 9. To keep the overflow at most 2, c must be at least 7.
 *
 * CONSTRAINTS
 *   - 1 <= n <= 10^5
 *   - 0 <= shifts.length <= 10^5
 *   - 0 <= L <= R < n
 *   - |delta| <= 10^13; every load and overflow total fits in a long
 *   - 0 <= budget
 *
 * BEFORE YOU TYPE
 * Questions this paragraph asks (one line each, mapped to a subpattern):
 *   1.
 *   2.
 *   3.
 * Solve order:
 * Complexity:
 */
public class TrafficBudget {
    public long[] loads(int n, long[][] shifts) {
        throw new UnsupportedOperationException("TODO");
    }
    public long overflow(long[] load, long c) {
        throw new UnsupportedOperationException("TODO");
    }
    public long minCapacity(long[] load, long budget) {
        throw new UnsupportedOperationException("TODO");
    }
}
