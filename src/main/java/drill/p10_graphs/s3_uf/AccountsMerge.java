package drill.p10_graphs.s3_uf;

import java.util.*;
import drill.common.*;

/*
 * Accounts Merge  (Medium)
 * Pattern: Graphs  >  Union-find
 *
 * PROBLEM
 * accounts[i] = [name, email1, email2, ...]. Two accounts belong to the same person if they
 * share any email (transitively). Two different people can share a name. Return one row per
 * person: the name, then that person's emails sorted (String.compareTo). Rows may be in any
 * order.
 *
 * NOTE
 * Union emails that appear in the same account. Do not union by name; two people can share
 * a name. Map each email to a name only after the components are known.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  [[John, johnsmith@mail.com, john_newyork@mail.com], [John, johnsmith@mail.com, john00@mail.com],
 *              [Mary, mary@mail.com], [John, johnnybravo@mail.com]]
 *     Output: [[John, john00@mail.com, john_newyork@mail.com, johnsmith@mail.com], [Mary, mary@mail.com],
 *              [John, johnnybravo@mail.com]]  (rows in any order)
 *
 * CONSTRAINTS
 *   - 1 <= accounts.size() <= 1000
 *   - 2 <= accounts.get(i).size() <= 10
 *   - 1 <= email length <= 30
 *
 * Target: O(n log n) to sort the groups
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * You need the actual shortest path or the list of edges in a component's spanning tree in
 * order. Union-find drops path information. BFS or Kruskal with an edge list is the
 * replacement.
 *   Which line of your code breaks?
 */
public class AccountsMerge {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        throw new UnsupportedOperationException("TODO");
    }
}
