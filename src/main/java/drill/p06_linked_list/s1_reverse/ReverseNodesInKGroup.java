package drill.p06_linked_list.s1_reverse;

import java.util.*;
import drill.common.*;

/*
 * Reverse Nodes in k-Group  (Hard)
 * Pattern: Linked list  >  Reverse a subchain
 *
 * PROBLEM
 * Reverse each consecutive group of k nodes. A final group shorter than k keeps its order.
 * O(1) extra.
 *
 * NOTE
 * Reverse each group of k. A remainder shorter than k stays in original order. Count before
 * you rewire.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  1 -> 2 -> 3 -> 4 -> 5, k = 2
 *     Output: 2 -> 1 -> 4 -> 3 -> 5
 *
 *   Example 2
 *     Input:  1 -> 2 -> 3 -> 4 -> 5, k = 3
 *     Output: 3 -> 2 -> 1 -> 4 -> 5
 *
 * CONSTRAINTS
 *   - 1 <= k <= number of nodes <= 5000
 *   - 0 <= node.val <= 1000
 *
 * Target: O(n) time, O(1) extra
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Reverse in groups of k, and leave a trailing short group alone. Count k nodes first; if
 * you cannot, do not reverse that group.
 *   Which line of your code breaks?
 */
public class ReverseNodesInKGroup {
    public ListNode reverseKGroup(ListNode head, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
