package drill.p06_linked_list.s1_reverse;

import java.util.*;
import drill.common.*;

/*
 * Reverse Linked List  (Easy)
 * Pattern: Linked list  >  Reverse a subchain
 *
 * PROBLEM
 * Given the head of a singly linked list, reverse the list and return the new head.
 *
 * Do it iteratively first. Then write a recursive version, and be ready to explain which
 * one uses O(n) stack space.
 *
 * HINT
 * Reverse the whole list iteratively. Then write it recursively and say which one uses O(n)
 * stack.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  1 -> 2 -> 3 -> 4 -> 5
 *     Output: 5 -> 4 -> 3 -> 2 -> 1
 *     Explanation: The links are turned around, so 5 becomes the new head.
 *
 *   Example 2
 *     Input:  (empty list)
 *     Output: (empty list)
 *
 * CONSTRAINTS
 *   - 0 <= number of nodes <= 5000
 *   - -5000 <= node.val <= 5000
 *
 * Target: O(n) time, O(1) extra iterative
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
public class ReverseLinkedList {
    public ListNode reverseList(ListNode head) {
        throw new UnsupportedOperationException("TODO");
    }
}
