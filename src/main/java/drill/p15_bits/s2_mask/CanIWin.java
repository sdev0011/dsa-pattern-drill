package drill.p15_bits.s2_mask;

import java.util.*;
import drill.common.*;

/*
 * Can I Win  (Medium)
 * Pattern: Bits  >  Bitmasks
 *
 * PROBLEM
 * Two players take turns choosing an integer from 1 to maxChoosableInteger. Each number can
 * be chosen only once in the whole game. Every chosen number is added to a running total,
 * and the first player to bring the total to desiredTotal or more wins.
 *
 * Both players play perfectly. Return true if the first player can force a win. If
 * desiredTotal is 0 or less, the first player wins immediately.
 *
 * HINT
 * Integers 1..maxChoosableInteger, used at most once. Two players add to a running total.
 * Can the first player force a total >= desired? Memo on the mask of used numbers. If the
 * sum of the pool is already < desired, return false immediately.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  maxChoosableInteger = 10, desiredTotal = 11
 *     Output: false
 *     Explanation: Whatever the first player picks (at most 10), the second player can
 *     add a number that reaches 11.
 *
 *   Example 2
 *     Input:  maxChoosableInteger = 10, desiredTotal = 0
 *     Output: true
 *
 * CONSTRAINTS
 *   - 1 <= maxChoosableInteger <= 20
 *   - 0 <= desiredTotal <= 300
 *
 * Target: O(2^n * n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * n is 40. A mask of visited items is impossible. Say the bound and look for a different
 * state (meet in the middle splits 40 into two 20s).
 *   Which line of your code breaks?
 */
public class CanIWin {
    public boolean canIWin(int maxChoosableInteger, int desiredTotal) {
        throw new UnsupportedOperationException("TODO");
    }
}
