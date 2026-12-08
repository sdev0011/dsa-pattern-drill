package drill.p13_greedy.s1_sortscan;

import java.util.*;
import drill.common.*;

/*
 * Assign Cookies  (Easy)
 * Pattern: Greedy  >  Sort, then one scan
 *
 * PROBLEM
 * Child i is content with a cookie of size >= g[i]. Each child gets at most one cookie,
 * each cookie goes to at most one child. Return the maximum number of content children.
 *
 * NOTE
 * Each child gets at most one cookie. Minimize nothing: maximize the number of content
 * children. Sort both arrays.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  g = {1, 2, 3}, s = {1, 1}
 *     Output: 1
 *
 *   Example 2
 *     Input:  g = {1, 2}, s = {1, 2, 3}
 *     Output: 2
 *
 * CONSTRAINTS
 *   - 0 <= g.length, s.length <= 3 * 10^4
 *   - 1 <= g[i], s[j] <= 2^31 - 1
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
public class AssignCookies {
    public int findContentChildren(int[] g, int[] s) {
        throw new UnsupportedOperationException("TODO");
    }
}
