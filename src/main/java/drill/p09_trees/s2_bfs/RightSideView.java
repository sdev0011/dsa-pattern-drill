package drill.p09_trees.s2_bfs;

import java.util.*;
import drill.common.*;

/*
 * Binary Tree Right Side View  (Medium)
 * Pattern: Binary trees  >  Level BFS
 *
 * PROBLEM
 * Imagine standing on the right side of a binary tree. Return the values of the nodes you
 * can see, from top to bottom: on each level, that is the rightmost node.
 *
 * HINT
 * The last node of each level, as seen from the right. Same BFS. A DFS that visits right
 * first and records the first time you reach a depth is the other valid answer.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  root = [1, 2, 3, null, 5, null, 4]
 *     Output: [1, 3, 4]
 *     Explanation: On level 0 you see 1, on level 1 you see 3, and on level 2 you see
 *     4.
 *
 *   Example 2
 *     Input:  root = [1, null, 3]
 *     Output: [1, 3]
 *
 * CONSTRAINTS
 *   - 0 <= number of nodes <= 100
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
public class RightSideView {
    public List<Integer> rightSideView(TreeNode root) {
        throw new UnsupportedOperationException("TODO");
    }
}
