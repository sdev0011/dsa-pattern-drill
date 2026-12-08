package drill.p09_trees.s2_bfs;

import java.util.*;
import drill.common.*;

/*
 * Zigzag Level Order  (Medium)
 * Pattern: Binary trees  >  Level BFS
 *
 * PROBLEM
 * Given the root of a binary tree, return its level order traversal in zigzag order: level
 * 0 from left to right, level 1 from right to left, level 2 from left to right again, and
 * so on.
 *
 * HINT
 * Alternate the direction each level. Collect the level normally and reverse odd levels, or
 * use a deque and push on opposite ends. Do not reverse the queue of nodes still to visit.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  root = [3, 9, 20, null, null, 15, 7]
 *     Output: [[3], [20, 9], [15, 7]]
 *     Explanation: Level 1 is read right to left, so it becomes [20, 9].
 *
 *   Example 2
 *     Input:  root = [1, 2, 3, 4, null, null, 5]
 *     Output: [[1], [3, 2], [4, 5]]
 *
 * CONSTRAINTS
 *   - 0 <= number of nodes <= 2000
 *   - -100 <= node.val <= 100
 *
 * Target: O(n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Edge weights appear. Level order is no longer distance. Switch to Dijkstra or 0-1 BFS.
 *   Which line of your code breaks?
 */
public class ZigzagLevelOrder {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        throw new UnsupportedOperationException("TODO");
    }
}
