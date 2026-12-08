package drill.p10_graphs.s2_topo;

import java.util.*;
import drill.common.*;

/*
 * Course Schedule  (Medium)
 * Pattern: Graphs  >  Topological order
 *
 * PROBLEM
 * There are numCourses courses labelled 0 to numCourses - 1. Each prerequisites[i] =
 * {course, prereq} means you must take prereq before course.
 *
 * Return true if it is possible to finish every course. That is impossible exactly when the
 * prerequisites form a cycle.
 *
 * HINT
 * Can you finish every course? Return false when Kahn's order is shorter than n. DFS colors
 * (white/gray/black) are the other correct detector.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  numCourses = 2, prerequisites = {{1, 0}}
 *     Output: true
 *     Explanation: Take course 0, then course 1.
 *
 *   Example 2
 *     Input:  numCourses = 2, prerequisites = {{1, 0}, {0, 1}}
 *     Output: false
 *
 * CONSTRAINTS
 *   - 1 <= numCourses <= 2000
 *   - 0 <= prerequisites.length <= 5000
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
public class CourseSchedule {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        throw new UnsupportedOperationException("TODO");
    }
}
