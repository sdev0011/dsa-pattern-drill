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
 * WHAT TO IMPLEMENT
 * merge(streams): each warehouse w has a list of shipments {eta, weight} sorted by eta.
 * Merge them into one list of rows {eta, weight, w} sorted by eta. Rows with equal etas are
 * ordered by warehouse index, and rows from the same warehouse keep their original order.
 * Use a heap of stream heads, not a full sort.
 *
 * longestExactSegment(merged, truck): weights are positive. Find the longest contiguous run
 * of rows whose weights add up to exactly truck (use long). Return {startIndex, endIndex}
 * inclusive; on a tie, return the run that starts first; return {} if none exists.
 *
 * EXAMPLES
 *   Example 1
 *     merge({ {{1, 5}, {4, 2}}, {{1, 3}, {2, 4}}, {} })
 *       -> {{1, 5, 0}, {1, 3, 1}, {2, 4, 1}, {4, 2, 0}}
 *     longestExactSegment(that, 7) -> {1, 2}
 *     longestExactSegment(that, 9) -> {1, 3}
 *     Explanation: The merged list has weights 5, 3, 4, 2. The run 3 + 4 = 7 covers
 *     indexes 1 to 2.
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
