package drill.p10_graphs.s2_topo;

import java.util.*;
import drill.common.*;

/*
 * Parallel Courses  (Medium)
 * Pattern: Graphs  >  Topological order
 *
 * PROBLEM
 * Courses 1..n. relations[i] = {prev, next}: prev must be finished in an earlier semester
 * than next (note: LeetCode uses this order here). Any number of courses fit in one
 * semester. Return the minimum number of semesters, or -1 if a cycle makes it impossible.
 *
 * NOTE
 * Minimum semesters if every ready course can run in the same semester. That is the longest
 * chain of prerequisites, which equals the number of Kahn rounds when you pop the whole
 * queue each round. It is not n minus something.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  n = 3, relations = {{1, 3}, {2, 3}}
 *     Output: 2
 *
 *   Example 2
 *     Input:  n = 3, relations = {{1, 2}, {2, 3}, {3, 1}}
 *     Output: -1
 *
 * CONSTRAINTS
 *   - 1 <= n <= 5000
 *   - 0 <= relations.length <= 5000
 *   - 1 <= prev, next <= n, prev != next
 *   - pairs are unique
 *
 * Target: O(n + e) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * You may take at most W ready nodes per step. Same Kahn loop, but each round pops at most
 * W zeros. That round count is the number of terms.
 *   Which line of your code breaks?
 */
public class ParallelCourses {
    public int minimumSemesters(int n, int[][] relations) {
        throw new UnsupportedOperationException("TODO");
    }
}
