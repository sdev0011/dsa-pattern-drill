package drill.p15_bits.s2_mask;

import java.util.*;
import drill.common.*;

/*
 * Can I Win  (Medium)
 * Pattern: Bits  >  Bitmasks
 *
 * PROBLEM
 * Players alternately pick an unused integer from 1..maxChoosableInteger (<= 20) and add it
 * to a running total. Whoever first makes the total >= desiredTotal wins. Both play
 * optimally. Return true if the first player can force a win. desiredTotal <= 0 is an
 * immediate win for the first player.
 *
 * NOTE
 * Integers 1..maxChoosableInteger, used at most once. Two players add to a running total.
 * Can the first player force a total >= desired? Memo on the mask of used numbers. If the
 * sum of the pool is already < desired, return false immediately.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  maxChoosableInteger = 10, desiredTotal = 11
 *     Output: false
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
