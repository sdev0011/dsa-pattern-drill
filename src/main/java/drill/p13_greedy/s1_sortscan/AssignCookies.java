package drill.p13_greedy.s1_sortscan;

import java.util.*;
import drill.common.*;

/*
 * Assign Cookies  (Easy)
 * Pattern: Greedy  >  Sort, then one scan
 *
 * Each child gets at most one cookie. Minimize nothing: maximize the number of content
 * children. Sort both arrays.
 *
 * CONTRACT
 * Child i is content with a cookie of size >= g[i]. Each child gets at most one cookie,
 * each cookie goes to at most one child. Return the maximum number of content children.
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
