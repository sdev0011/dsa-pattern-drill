package drill.p06_linked_list.s1_reverse;

import java.util.*;
import drill.common.*;

/*
 * Swap Nodes in Pairs  (Medium)
 * Pattern: Linked list  >  Reverse a subchain
 *
 * PROBLEM
 * Swap every two adjacent nodes by rewiring (do not change any val). A trailing odd node
 * stays put.
 *
 * NOTE
 * Swap every two adjacent nodes by rewiring, not by copying values. A dummy makes the head
 * swap ordinary.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  1 -> 2 -> 3 -> 4
 *     Output: 2 -> 1 -> 4 -> 3
 *
 *   Example 2
 *     Input:  1 -> 2 -> 3
 *     Output: 2 -> 1 -> 3
 *
 * CONSTRAINTS
 *   - 0 <= number of nodes <= 100
 *   - 0 <= node.val <= 100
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
public class SwapNodesInPairs {
    public ListNode swapPairs(ListNode head) {
        throw new UnsupportedOperationException("TODO");
    }
}
