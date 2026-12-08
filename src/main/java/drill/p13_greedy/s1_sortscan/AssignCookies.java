package drill.p13_greedy.s1_sortscan;

import java.util.*;
import drill.common.*;

/*
 * Assign Cookies  (Easy)
 * Pattern: Greedy  >  Sort, then one scan
 *
 * PROBLEM
 * You are a parent handing out cookies. Child i is happy only with a cookie of size at
 * least g[i], and cookie j has size s[j]. Each child gets at most one cookie, and each
 * cookie goes to at most one child.
 *
 * Return the largest number of children you can make happy.
 *
 * HINT
 * Each child gets at most one cookie. Minimize nothing: maximize the number of content
 * children. Sort both arrays.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  g = {1, 2, 3}, s = {1, 1}
 *     Output: 1
 *     Explanation: Both cookies have size 1, so only the child with greed 1 can be
 *     satisfied.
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
