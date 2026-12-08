package drill.p10_graphs.s2_topo;

import java.util.*;
import drill.common.*;

/*
 * Course Schedule II  (Medium)
 * Pattern: Graphs  >  Topological order
 *
 * Return any valid order, or an empty array if it is impossible. The Kahn output is the
 * order. A priority queue instead of a plain queue gives the lexicographically smallest
 * order.
 *
 * CONTRACT
 * Same input as Course Schedule. Return any order that takes every course after its
 * prerequisites, or an empty array if impossible. The tests accept any valid order.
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
public class CourseScheduleII {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        throw new UnsupportedOperationException("TODO");
    }
}
