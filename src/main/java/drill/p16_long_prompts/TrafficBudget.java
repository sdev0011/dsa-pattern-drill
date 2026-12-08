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
 * CONTRACT FOR THIS FILE
 * Buckets 0..n-1 start at load 0. shifts[i] = {L, R, delta}: add delta (signed 64-bit) to
 * every bucket in [L, R] inclusive.
 * loads: the load of every bucket after all shifts (do not loop over each range).
 * overflow: sum over buckets of max(0, load[i] - c).
 * minCapacity: the smallest c >= 0 with overflow(load, c) <= budget. overflow only falls as
 * c grows.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  n = 5, shifts = SHIFTS
 *     Output: {5, 8, 8, 2, 3}
 *
 *   Example 2
 *     Input:  n = 3, shifts = {{2, 2, 7}}
 *     Output: {0, 0, 7}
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
