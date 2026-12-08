package drill.p13_greedy.s1_sortscan;

import java.util.*;
import drill.common.*;

/*
 * Hand of Straights  (Medium)
 * Pattern: Greedy  >  Sort, then one scan
 *
 * PROBLEM
 * Return true if hand can be split into groups of groupSize consecutive values, every card
 * used once.
 *
 * NOTE
 * Group the hand into consecutive straights of size groupSize. A frequency map, always
 * starting a group at the smallest remaining card. A heap of the keys also works. If you
 * sort a copy of the hand, do not hide an O(n groupSize) scan.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  hand = {1, 2, 3, 6, 2, 3, 4, 7, 8}, groupSize = 3
 *     Output: true
 *
 *   Example 2
 *     Input:  hand = {1, 2, 3, 4, 5}, groupSize = 4
 *     Output: false
 *
 * CONSTRAINTS
 *   - 1 <= hand.length <= 10^4
 *   - 0 <= hand[i] <= 10^9
 *   - 1 <= groupSize <= hand.length
 *
 * Target: O(n log n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Items have two competing keys that do not share an order (weight and value with a
 * capacity). Greedy by ratio fails. That is knapsack DP.
 *   Which line of your code breaks?
 */
public class HandOfStraights {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        throw new UnsupportedOperationException("TODO");
    }
}
