package drill.p06_linked_list.s3_dummy;

import java.util.*;
import drill.common.*;

/*
 * Add Two Numbers  (Medium)
 * Pattern: Linked list  >  Dummy, merge, split
 *
 * PROBLEM
 * Two non-negative integers are stored as linked lists, one digit per node, with the least
 * significant digit first. Add the two numbers and return the sum as a list in the same
 * format.
 *
 * Neither number has leading zeros, except the number 0 itself.
 *
 * HINT
 * Digits are stored least-significant first. Add with a carry. The loop must continue while
 * either list remains or the carry is 1. A dummy absorbs a new head.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  l1 = 2 -> 4 -> 3, l2 = 5 -> 6 -> 4   (342 + 465)
 *     Output: 7 -> 0 -> 8   (807)
 *     Explanation: 342 + 465 = 807, which is stored as 7 -> 0 -> 8.
 *
 *   Example 2
 *     Input:  l1 = 9 -> 9 -> 9 -> 9 -> 9 -> 9 -> 9, l2 = 9 -> 9 -> 9 -> 9
 *     Output: 8 -> 9 -> 9 -> 9 -> 0 -> 0 -> 0 -> 1
 *
 * CONSTRAINTS
 *   - 1 <= nodes in each list <= 100
 *   - 0 <= node.val <= 9
 *   - no leading zeros, except the number 0 itself
 *
 * Target: O(n + m) time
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
public class AddTwoNumbers {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        throw new UnsupportedOperationException("TODO");
    }
}
