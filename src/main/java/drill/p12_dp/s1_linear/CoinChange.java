package drill.p12_dp.s1_linear;

import java.util.*;
import drill.common.*;

/*
 * Coin Change  (Medium)
 * Pattern: Dynamic programming  >  Take or skip
 *
 * PROBLEM
 * Given coin denominations coins (you have an unlimited number of each) and an amount,
 * return the fewest coins that add up to exactly amount. If it cannot be done, return -1.
 * An amount of 0 needs 0 coins.
 *
 * HINT
 * Minimum number of coins to make amount. Unlimited supply. If amount is impossible return
 * -1. Upward loop.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  coins = {1, 2, 5}, amount = 11
 *     Output: 3
 *     Explanation: 11 = 5 + 5 + 1 uses 3 coins.
 *
 *   Example 2
 *     Input:  coins = {2}, amount = 3
 *     Output: -1
 *
 * CONSTRAINTS
 *   - 1 <= coins.length <= 12
 *   - 1 <= coins[i] <= 2^31 - 1
 *   - 0 <= amount <= 10^4
 *
 * Target: O(amount * coins) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Houses are in a circle. Run the linear robber twice: exclude the last house, exclude the
 * first, take the max. Do not try to add a circular bit to the same array in one pass.
 *   Which line of your code breaks?
 */
public class CoinChange {
    public int coinChange(int[] coins, int amount) {
        throw new UnsupportedOperationException("TODO");
    }
}
