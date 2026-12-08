package drill.p16_long_prompts;

import java.util.*;
import drill.common.*;

/*
 * Packer schedule  (Amazon-style, Hard)
 * Long prompt: more than one pattern hides in this paragraph.
 *
 * A fulfillment center releases tomorrow's wave as closed intervals [startMinute,
 * endMinute]. An order occupies one packer for that whole interval and cannot be paused or
 * split. Leadership wants two numbers, and they are not the same algorithm. First: if you
 * staff a single packer, what is the maximum number of orders that packer can finish? The
 * packer may only start an order at or after the previous order's end. Second: if every
 * order must be packed, what is the minimum number of packers? Two orders that touch at an
 * endpoint cannot share a packer, because the first packer is still busy at that minute. n
 * is up to 100,000. A solution that sorts by start and always takes the next interval that
 * fits will match the sample for one of the two questions and fail the other.
 *
 * WHAT TO IMPLEMENT
 * Implement two methods on the same list of orders, each order a closed interval
 * {startMinute, endMinute}.
 *
 * maxOrdersOnePacker(orders): one packer, one order at a time, no pausing. An order may
 * start at or after the minute the previous one ends. Return the maximum number of orders.
 *
 * minPackers(orders): every order must be packed. Two orders that touch at an endpoint
 * cannot share a packer, because the first packer is still busy at that minute. Return the
 * minimum number of packers.
 *
 * EXAMPLES
 *   Example 1
 *     orders = {{1, 4}, {4, 6}, {5, 7}, {7, 9}}
 *     maxOrdersOnePacker(orders) -> 3
 *     minPackers(orders)         -> 2
 *     Explanation: One packer can do [1,4], then [4,6], then [7,9] (3 orders). Every
 *     minute has at most two orders running at once, so 2 packers are enough.
 *
 *   Example 2
 *     orders = {{0, 10}, {1, 2}, {3, 4}, {5, 6}}
 *     maxOrdersOnePacker(orders) -> 3   (sorting by start would take only [0,10])
 *     minPackers(orders)         -> 2
 *
 * CONSTRAINTS
 *   - 0 <= n <= 10^5
 *   - 0 <= startMinute <= endMinute <= 10^9
 *
 * BEFORE YOU TYPE
 * Questions this paragraph asks (one line each, mapped to a subpattern):
 *   1.
 *   2.
 *   3.
 * Solve order:
 * Complexity:
 */
public class PackerSchedule {
    public int maxOrdersOnePacker(int[][] orders) {
        throw new UnsupportedOperationException("TODO");
    }
    public int minPackers(int[][] orders) {
        throw new UnsupportedOperationException("TODO");
    }
}
