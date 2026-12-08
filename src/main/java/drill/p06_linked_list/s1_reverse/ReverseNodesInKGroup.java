package drill.p06_linked_list.s1_reverse;

import java.util.*;
import drill.common.*;

/*
 * Reverse Nodes in k-Group  (Hard)
 * Pattern: Linked list  >  Reverse a subchain
 *
 * PROBLEM
 * Given the head of a linked list and an integer k, reverse the nodes k at a time and
 * return the new head. If the number of nodes left at the end is less than k, those nodes
 * keep their original order.
 *
 * Use O(1) extra memory and change links, not values.
 *
 * HINT
 * Reverse each group of k. A remainder shorter than k stays in original order. Count before
 * you rewire.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  1 -> 2 -> 3 -> 4 -> 5, k = 2
 *     Output: 2 -> 1 -> 4 -> 3 -> 5
 *     Explanation: Groups (1,2) and (3,4) are reversed. Node 5 is a group shorter than
 *     k, so it stays.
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
