package drill.p16_long_prompts;

import java.util.*;
import drill.common.*;

/*
 * Pricing desk, cooldown and a cap  (Google-style, Hard)
 * Long prompt: more than one pattern hides in this paragraph.
 *
 * A pricing service sees a daily price array of length n, up to 100,000. You may hold at
 * most one unit. Each day you may buy, sell, or do nothing, in an order the problem will
 * let you define as long as you cannot buy and sell the same unit on a contradictory
 * schedule. First version: after you sell, you must wait `cool` full days before you buy
 * again. cool is at most 10. Maximize profit. Second version, asked only after the first is
 * accepted: there is no cooldown, but you may complete at most K sells. K is at most 100.
 * An O(n^2) recurrence will not pass the first version, and an O(nK) recurrence with K
 * equal to n would not pass a version of the second that the interviewer may threaten.
 * Greedy, summing every upward day, is the right answer only when cool is 0 and K is
 * unlimited. Say the sentence that kills the greedy as soon as cool is positive.
 *
 * CONTRACT FOR THIS FILE
 * prices[i] is the price on day i. Hold at most one unit.
 * maxProfitWithCooldown: after selling on day i you may buy again only on day i + cool + 1
 * or later (cool <= 10).
 * maxProfitAtMostKSells: no cooldown, at most k completed sells (k <= 100). n up to 100000.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  prices = {1, 2, 3, 0, 2}, cool = 1
 *     Output: 3
 *
 *   Example 2
 *     Input:  prices = {1, 2, 3, 0, 2}, cool = 0
 *     Output: 4
 *
 * CONSTRAINTS
 *   - 1 <= prices.length <= 10^5
 *   - 0 <= prices[i] <= 10^4
 *   - 0 <= cool <= 10
 *   - 0 <= k <= 100
 *
 * BEFORE YOU TYPE
 * Questions this paragraph asks (one line each, mapped to a subpattern):
 *   1.
 *   2.
 *   3.
 * Solve order:
 * Complexity:
 */
public class PricingDesk {
    public long maxProfitWithCooldown(int[] prices, int cool) {
        throw new UnsupportedOperationException("TODO");
    }
    public long maxProfitAtMostKSells(int[] prices, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
