package drill.p16_long_prompts;

import java.util.*;
import drill.common.*;

/*
 * Stream analytics desk  (Amazon-style, Hard)
 * Long prompt: more than one pattern hides in this paragraph.
 *
 * Three endpoints were filed as one ticket because they all say subarray. They do not share
 * an algorithm, and the values do not even have the same constraints. Endpoint A: an array
 * of ints that may be negative, count the subarrays whose sum is exactly K. Endpoint B: a
 * different array, the longest subarray that contains at most two distinct values. Endpoint
 * C: a third array, the median of every window of length W, W odd so the median is a single
 * element. Each array has length up to 100,000. The reviewer who wrote the ticket used one
 * sliding window for the sample of endpoint B and pasted it onto A and C. Show the
 * counterexample that breaks A (a negative number inside the array) and the complexity that
 * breaks C if each window is sorted from scratch. Then give the three structures. You may
 * assume W is at least 1 and no larger than the array.
 *
 * CONTRACT FOR THIS FILE
 * Three endpoints, three different arrays, each length up to 100000.
 * countSumK: values may be negative; count subarrays whose sum is exactly k.
 * longestTwoDistinct: length of the longest subarray with at most two distinct values (a
 * non-empty).
 * windowMedians: w is odd, 1 <= w <= n; the median (middle element) of every window of
 * length w.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  a = {1, -1, 1, -1}, k = 0
 *     Output: 4
 *
 *   Example 2
 *     Input:  a = {3, 4, 7, 2, -3, 1, 4, 2}, k = 7
 *     Output: 4
 *
 * CONSTRAINTS
 *   - 1 <= a.length <= 10^5 for each endpoint
 *   - countSumK: -10^4 <= a[i] <= 10^4, -10^7 <= k <= 10^7
 *   - windowMedians: -2^31 <= a[i] <= 2^31 - 1, w is odd, 1 <= w <= a.length
 *
 * BEFORE YOU TYPE
 * Questions this paragraph asks (one line each, mapped to a subpattern):
 *   1.
 *   2.
 *   3.
 * Solve order:
 * Complexity:
 */
public class StreamAnalyticsDesk {
    public long countSumK(int[] a, int k) {
        throw new UnsupportedOperationException("TODO");
    }
    public int longestTwoDistinct(int[] a) {
        throw new UnsupportedOperationException("TODO");
    }
    public int[] windowMedians(int[] a, int w) {
        throw new UnsupportedOperationException("TODO");
    }
}
