package drill.p06_linked_list.s2_cycle;

import java.util.*;
import drill.common.*;

/*
 * Middle of the Linked List  (Easy)
 * Pattern: Linked list  >  Fast and slow
 *
 * PROBLEM
 * Given the head of a non-empty linked list, return its middle node. If the list has an
 * even number of nodes, return the second of the two middle nodes. Do it in one pass.
 *
 * HINT
 * Return the middle. On an even length, return the second middle. One fast/slow walk, no
 * length count.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  1 -> 2 -> 3 -> 4 -> 5
 *     Output: the node with val 3
 *     Explanation: The list has 5 nodes, so the middle is the 3rd one.
 *
 *   Example 2
 *     Input:  1 -> 2 -> 3 -> 4 -> 5 -> 6
 *     Output: the node with val 4
 *
 * CONSTRAINTS
 *   - 1 <= number of nodes <= 100
 *   - 1 <= node.val <= 100
 *
 * Target: O(n) time, O(1) extra
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * The list can contain a cycle and you need the length of the cycle, not the entrance.
 * After they meet, freeze one pointer and count the lap.
 *   Which line of your code breaks?
 */
public class MiddleOfLinkedList {
    public ListNode middleNode(ListNode head) {
        throw new UnsupportedOperationException("TODO");
    }
}
