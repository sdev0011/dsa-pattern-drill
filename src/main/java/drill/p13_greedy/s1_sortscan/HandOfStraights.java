package drill.p13_greedy.s1_sortscan;

import java.util.*;
import drill.common.*;

/*
 * Hand of Straights  (Medium)
 * Pattern: Greedy  >  Sort, then one scan
 *
 * Group the hand into consecutive straights of size groupSize. A frequency map, always
 * starting a group at the smallest remaining card. A heap of the keys also works. If you
 * sort a copy of the hand, do not hide an O(n groupSize) scan.
 *
 * CONTRACT
 * Return true if hand can be split into groups of groupSize consecutive values, every card
 * used once.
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
