package drill.p16_long_prompts;

import java.util.*;
import drill.common.*;

/*
 * Aisle stacks  (Amazon-style, Hard)
 * Long prompt: more than one pattern hides in this paragraph.
 *
 * An aisle is a row of n stack heights, n up to 100,000. The shrink-wrap machine needs the
 * largest rectangle that fits under the histogram: width times the shortest stack it
 * covers, contiguous columns only. That is the first number. The scanner team, in the same
 * ticket, needs a different number and you should not derive it from the rectangle. For
 * every window of exactly W consecutive stacks, report the maximum height inside that
 * window. W is given and is at least 1. Both answers must be linear in n after you have
 * read the input. A sparse table for the window maximum is acceptable only as a remark; the
 * expected structure is a deque. Do not mutate the height array while computing the
 * rectangle if the window pass still needs the original heights. Equal heights are allowed.
 * A window maximum that uses a heap will be asked to improve.
 *
 * WHAT TO IMPLEMENT
 * heights[i] is the height of stack i (up to 10^9, so use long for areas). Do not modify
 * heights.
 *
 * largestRectangle(heights) returns the largest area of width * minimum height over
 * contiguous stacks.
 * windowMax(heights, w) returns the maximum of every window of exactly w consecutive
 * stacks, from left to right.
 *
 * EXAMPLES
 *   Example 1
 *     largestRectangle({2, 1, 5, 6, 2, 3}) -> 10
 *     windowMax({2, 1, 5, 6, 2, 3}, 3)     -> {5, 6, 6, 6}
 *     Explanation: For 2, 1, 5, 6, 2, 3 the largest rectangle is 5 * 2 = 10, and the
 *     windows of 3 have maximums 5, 6, 6, 6.
 *
 * CONSTRAINTS
 *   - 1 <= w <= heights.length <= 10^5
 *   - 0 <= heights[i] <= 10^9
 *
 * BEFORE YOU TYPE
 * Questions this paragraph asks (one line each, mapped to a subpattern):
 *   1.
 *   2.
 *   3.
 * Solve order:
 * Complexity:
 */
public class AisleStacks {
    public long largestRectangle(int[] heights) {
        throw new UnsupportedOperationException("TODO");
    }
    public int[] windowMax(int[] heights, int w) {
        throw new UnsupportedOperationException("TODO");
    }
}
