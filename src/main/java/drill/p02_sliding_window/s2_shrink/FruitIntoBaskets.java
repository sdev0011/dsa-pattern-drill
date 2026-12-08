package drill.p02_sliding_window.s2_shrink;

import java.util.*;
import drill.common.*;

/*
 * Fruit Into Baskets  (Medium)
 * Pattern: Sliding window  >  Shrink until valid
 *
 * PROBLEM
 * You walk past a row of trees; fruits[i] is the fruit type of tree i. You carry two
 * baskets, and each basket holds only one type of fruit (but any amount of it).
 *
 * Starting at any tree, you pick exactly one fruit from every tree while moving right, and
 * you must stop as soon as a tree's fruit does not fit in either basket. Return the maximum
 * number of fruits you can collect. In other words: find the longest contiguous subarray
 * with at most 2 distinct values.
 *
 * HINT
 * Longest subarray with at most 2 distinct values.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  fruits = {1, 2, 1}
 *     Output: 3
 *     Explanation: Collect from all three trees. Only two types (1 and 2) are
 *     involved.
 *
 *   Example 2
 *     Input:  fruits = {0, 1, 2, 2}
 *     Output: 3
 *
 * CONSTRAINTS
 *   - 1 <= fruits.length <= 10^5
 *   - 0 <= fruits[i] < fruits.length
 *
 * Target: O(n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Values may be negative and you still want a shortest subarray with sum at least k. The
 * shrink proof dies. Use prefix plus a monotonic deque.
 *   Which line of your code breaks?
 */
public class FruitIntoBaskets {
    public int totalFruit(int[] fruits) {
        throw new UnsupportedOperationException("TODO");
    }
}
