package drill.p06_linked_list.s3_dummy;

import java.util.*;
import drill.common.*;

/*
 * Partition List  (Medium)
 * Pattern: Linked list  >  Dummy, merge, split
 *
 * PROBLEM
 * Given the head of a linked list and a value x, rearrange the list so that every node with
 * a value less than x comes before every node with a value greater than or equal to x.
 *
 * Within each of the two groups, keep the nodes in their original order. Return the new
 * head.
 *
 * HINT
 * Nodes less than x come before nodes greater or equal, stable. Two dummy lists, then join.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  1 -> 4 -> 3 -> 2 -> 5 -> 2, x = 3
 *     Output: 1 -> 2 -> 2 -> 4 -> 3 -> 5
 *     Explanation: The nodes below 3 are 1, 2, 2 in their original order. The rest are
 *     4, 3, 5, also in order.
 *
 *   Example 2
 *     Input:  2 -> 1, x = 2
 *     Output: 1 -> 2
 *
 * CONSTRAINTS
 *   - 0 <= number of nodes <= 200
 *   - -100 <= node.val <= 100
 *   - -200 <= x <= 200
 *
 * Target: O(n) time, O(1) extra
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * k sorted lists, not two. A dummy merge of two at a time is O(kn). Switch to a size-k
 * heap.
 *   Which line of your code breaks?
 */
public class PartitionList {
    public ListNode partition(ListNode head, int x) {
        throw new UnsupportedOperationException("TODO");
    }
}
