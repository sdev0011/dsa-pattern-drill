package drill.p13_greedy.s1_sortscan;

import java.util.*;
import drill.common.*;

/*
 * Queue Reconstruction by Height  (Medium)
 * Pattern: Greedy  >  Sort, then one scan
 *
 * People are (h, k), k means how many people in front are taller or equal. Sort by height
 * descending, insert at index k. Say why shorter people already in the list do not affect
 * k.
 *
 * CONTRACT
 * people[i] = {h, k}: k people in front of this person have height >= h. Return the queue
 * (front first) that satisfies every k. The answer is unique.
 *
 * Target: O(n^2) for list insert, or O(n log n) with a tree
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
public class QueueReconstructionByHeight {
    public int[][] reconstructQueue(int[][] people) {
        throw new UnsupportedOperationException("TODO");
    }
}
