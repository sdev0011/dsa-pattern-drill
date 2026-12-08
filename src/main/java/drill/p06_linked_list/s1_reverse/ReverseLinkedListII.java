package drill.p06_linked_list.s1_reverse;

import java.util.*;
import drill.common.*;

/*
 * Reverse Linked List II  (Medium)
 * Pattern: Linked list  >  Reverse a subchain
 *
 * PROBLEM
 * Given the head of a linked list and two 1-based positions left <= right, reverse only the
 * nodes from position left to position right, and return the head of the whole list.
 *
 * HINT
 * Reverse only the segment from position left to right. The node just before left is the
 * hinge.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  1 -> 2 -> 3 -> 4 -> 5, left = 2, right = 4
 *     Output: 1 -> 4 -> 3 -> 2 -> 5
 *     Explanation: Positions 2 to 4 hold 2 -> 3 -> 4. Reversed they become 4 -> 3 ->
 *     2, and the rest of the list stays in place.
 *
 *   Example 2
 *     Input:  5, left = 1, right = 1
 *     Output: 5
 *
 * CONSTRAINTS
 *   - 1 <= number of nodes n <= 500
 *   - -500 <= node.val <= 500
 *   - 1 <= left <= right <= n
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
public class ReverseLinkedListII {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        throw new UnsupportedOperationException("TODO");
    }
}
