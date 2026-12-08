package drill.p13_greedy.s1_sortscan;

import java.util.*;
import drill.common.*;

/*
 * Queue Reconstruction by Height  (Medium)
 * Pattern: Greedy  >  Sort, then one scan
 *
 * PROBLEM
 * People stand in a queue, but the list you are given is shuffled. Each person is {h, k}: h
 * is their height, and k is how many people in front of them have a height greater than or
 * equal to h.
 *
 * Rebuild the queue and return it from front to back. The input always describes exactly
 * one valid queue.
 *
 * HINT
 * People are (h, k), k means how many people in front are taller or equal. Sort by height
 * descending, insert at index k. Say why shorter people already in the list do not affect
 * k.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  people = {{7, 0}, {4, 4}, {7, 1}, {5, 0}, {6, 1}, {5, 2}}
 *     Output: {{5, 0}, {7, 0}, {5, 2}, {6, 1}, {4, 4}, {7, 1}}
 *     Explanation: In the answer, [5,2] has 5 and 7 in front of it (two people of
 *     height at least 5), and [4,4] has four people taller in front of it.
 *
 *   Example 2
 *     Input:  people = {{6, 0}, {5, 0}, {4, 0}, {3, 2}, {2, 2}, {1, 4}}
 *     Output: {{4, 0}, {5, 0}, {2, 2}, {3, 2}, {1, 4}, {6, 0}}
 *
 * CONSTRAINTS
 *   - 1 <= people.length <= 2000
 *   - 0 <= h <= 10^6
 *   - 0 <= k < people.length
 *   - the input always has a valid queue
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
