package drill.p13_greedy.s2_reach;

import java.util.*;
import drill.common.*;

/*
 * Candy  (Hard)
 * Pattern: Greedy  >  Reach, jumps, and gas
 *
 * PROBLEM
 * Every child gets at least 1 candy. A child with a higher rating than a neighbour gets
 * more candy than that neighbour. Return the minimum total.
 *
 * NOTE
 * Each child gets at least 1. A higher rating than a neighbor gets more candies than that
 * neighbor. Two passes: left-to-right for the left neighbor, right-to-left for the right
 * neighbor, take the max. A single pass misses a descending run.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  ratings = {1, 0, 2}
 *     Output: 5
 *
 *   Example 2
 *     Input:  ratings = {1, 2, 2}
 *     Output: 4
 *
 * CONSTRAINTS
 *   - 1 <= ratings.length <= 2 * 10^4
 *   - 0 <= ratings[i] <= 2 * 10^4
 *
 * Target: O(n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Jumps have a score you want to maximize, not a count you want to minimize (Jump Game VI).
 * The reach integer is not enough. That is a deque.
 *   Which line of your code breaks?
 */
public class Candy {
    public int candy(int[] ratings) {
        throw new UnsupportedOperationException("TODO");
    }
}
