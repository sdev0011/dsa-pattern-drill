package drill.p10_graphs.s3_uf;

import java.util.*;
import drill.common.*;

/*
 * Accounts Merge  (Medium)
 * Pattern: Graphs  >  Union-find
 *
 * PROBLEM
 * Each account is a list whose first element is a name and whose remaining elements are
 * emails. Two accounts belong to the same person if they share at least one email, directly
 * or through a chain of accounts. Two different people can have the same name.
 *
 * Merge the accounts. Each result row is the name followed by that person's emails in
 * sorted order (String.compareTo). Rows can be in any order.
 *
 * HINT
 * Union emails that appear in the same account. Do not union by name; two people can share
 * a name. Map each email to a name only after the components are known.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  [[John, johnsmith@mail.com, john_newyork@mail.com], [John, johnsmith@mail.com, john00@mail.com],
 *              [Mary, mary@mail.com], [John, johnnybravo@mail.com]]
 *     Output: [[John, john00@mail.com, john_newyork@mail.com, johnsmith@mail.com], [Mary, mary@mail.com],
 *              [John, johnnybravo@mail.com]]  (rows in any order)
 *     Explanation: The first two John accounts share johnsmith@mail.com, so they
 *     merge. The third John shares nothing, so he stays separate.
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
