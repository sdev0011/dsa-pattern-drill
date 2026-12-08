package drill.p16_long_prompts;

import java.util.*;
import drill.common.*;

/*
 * Merged shipment window  (Amazon-style, Hard)
 * Long prompt: more than one pattern hides in this paragraph.
 *
 * k regional warehouses each expose a stream of shipments sorted by ETA. A shipment is an
 * ETA and a positive weight. The global desk wants one stream sorted by ETA, stable on the
 * original warehouse order when ETAs tie. After the merge, the desk asks for the longest
 * contiguous segment of the merged stream whose weights sum to exactly the truck capacity
 * T. If several segments have that length, return the one with the smallest starting ETA.
 * If none do, return an empty segment. The total number of shipments is up to 100,000. k is
 * up to 1,000. Weights are positive and fit in 32 bits; the sum of a segment must be
 * computed in 64 bits. A solution that concatenates the streams and sorts them is
 * acceptable only if you also give the faster merge, because the interviewer will ask why
 * you sorted sorted data.
 *
 * CONTRACT FOR THIS FILE
 * streams[w] is warehouse w's shipments {eta, weight}, sorted by eta; weights are positive.
 * merge: one list of rows {eta, weight, w}, sorted by eta; equal etas ordered by warehouse
 * index, and within one warehouse in original order. Use a heap of stream heads (O(n log
 * k)), not a full sort.
 * longestExactSegment: over the merged list, the longest contiguous run whose weights sum
 * to exactly truck (64-bit). Return {startIndex, endIndex} inclusive; on a length tie the
 * smaller start; {} if none.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  merged = {{1, 2, 0}, {2, 2, 0}, {3, 2, 0}}, truck = 2
 *     Output: {0, 0}
 *
 *   Example 2
 *     Input:  merged = {{1, 3, 0}, {2, 1, 0}, {3, 1, 0}, {4, 1, 0}}, truck = 3
 *     Output: {1, 3}
 *
 * CONSTRAINTS
 *   - 1 <= streams.length <= 1000
 *   - total shipments <= 10^5
 *   - 0 <= eta <= 10^12
 *   - 1 <= weight <= 2^31 - 1
 *   - 1 <= truck <= 10^18
 *
 * BEFORE YOU TYPE
 * Questions this paragraph asks (one line each, mapped to a subpattern):
 *   1.
 *   2.
 *   3.
 * Solve order:
 * Complexity:
 */
public class MergedShipmentWindow {
    public long[][] merge(long[][][] streams) {
        throw new UnsupportedOperationException("TODO");
    }
    public int[] longestExactSegment(long[][] merged, long truck) {
        throw new UnsupportedOperationException("TODO");
    }
}
