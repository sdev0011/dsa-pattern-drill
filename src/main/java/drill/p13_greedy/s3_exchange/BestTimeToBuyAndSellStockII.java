package drill.p13_greedy.s3_exchange;

import java.util.*;
import drill.common.*;

/*
 * Best Time to Buy and Sell Stock II  (Easy)
 * Pattern: Greedy  >  Exchange argument
 *
 * PROBLEM
 * prices[i] is a stock's price on day i. You may buy and sell as many times as you like,
 * but you can hold at most one share at a time. Selling and buying again on the same day is
 * allowed.
 *
 * Return the maximum total profit.
 *
 * HINT
 * As many transactions as you want, hold at most one share. Sum every upward step. If a
 * cooldown or a fee appears, this greedy is over; that is DP.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  prices = {7, 1, 5, 3, 6, 4}
 *     Output: 7
 *     Explanation: Buy at 1, sell at 5 (+4). Buy at 3, sell at 6 (+3). Total 7.
 *
 *   Example 2
 *     Input:  prices = {1, 2, 3, 4, 5}
 *     Output: 4
 *
 * CONSTRAINTS
 *   - 1 <= prices.length <= 3 * 10^4
 *   - 0 <= prices[i] <= 10^4
 *
 * Target: O(n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * The objective is the ratio of two sums you both control (hire k workers). A single sort
 * no longer closes it. That went to two heaps.
 *   Which line of your code breaks?
 */
public class BestTimeToBuyAndSellStockII {
    public int maxProfit(int[] prices) {
        throw new UnsupportedOperationException("TODO");
    }
}
