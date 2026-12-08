package drill.p13_greedy.s1_sortscan;

import java.util.*;
import drill.common.*;

/*
 * Queue Reconstruction by Height  (Medium)
 * Pattern: Greedy  >  Sort, then one scan
 *
 * PROBLEM
 * people[i] = {h, k}: k people in front of this person have height >= h. Return the queue
 * (front first) that satisfies every k. The answer is unique.
 *
 * NOTE
 * People are (h, k), k means how many people in front are taller or equal. Sort by height
 * descending, insert at index k. Say why shorter people already in the list do not affect
 * k.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  people = {{7, 0}, {4, 4}, {7, 1}, {5, 0}, {6, 1}, {5, 2}}
 *     Output: {{5, 0}, {7, 0}, {5, 2}, {6, 1}, {4, 4}, {7, 1}}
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
