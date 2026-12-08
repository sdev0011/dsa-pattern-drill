package drill.p10_graphs.s2_topo;

import java.util.*;
import drill.common.*;

/*
 * Course Schedule II  (Medium)
 * Pattern: Graphs  >  Topological order
 *
 * PROBLEM
 * Same input as Course Schedule: prerequisites[i] = {course, prereq} means prereq comes
 * first.
 *
 * Return any order in which you could take all the courses, or an empty array if no order
 * exists. The tests accept any valid order.
 *
 * HINT
 * Return any valid order, or an empty array if it is impossible. The Kahn output is the
 * order. A priority queue instead of a plain queue gives the lexicographically smallest
 * order.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  numCourses = 2, prerequisites = {{1, 0}}
 *     Output: {0, 1}
 *     Explanation: Course 0 must come before course 1.
 *
 *   Example 2
 *     Input:  numCourses = 4, prerequisites = {{1, 0}, {2, 0}, {3, 1}, {3, 2}}
 *     Output: {0, 1, 2, 3} or {0, 2, 1, 3}
 *
 * CONSTRAINTS
 *   - 1 <= numCourses <= 2000
 *   - 0 <= prerequisites.length <= numCourses * (numCourses - 1)
 *   - 0 <= course, prereq < numCourses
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
public class CourseScheduleII {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        throw new UnsupportedOperationException("TODO");
    }
}
