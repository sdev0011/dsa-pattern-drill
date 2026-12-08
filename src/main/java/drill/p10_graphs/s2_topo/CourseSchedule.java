package drill.p10_graphs.s2_topo;

import java.util.*;
import drill.common.*;

/*
 * Course Schedule  (Medium)
 * Pattern: Graphs  >  Topological order
 *
 * PROBLEM
 * Courses 0..n-1. prerequisites[i] = {course, prereq}: prereq must be taken BEFORE course
 * (LeetCode order; the template's {before, after} is the reverse, so build the edge prereq
 * -> course). Return true if every course can be finished.
 *
 * NOTE
 * Can you finish every course? Return false when Kahn's order is shorter than n. DFS colors
 * (white/gray/black) are the other correct detector.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  numCourses = 2, prerequisites = {{1, 0}}
 *     Output: true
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
