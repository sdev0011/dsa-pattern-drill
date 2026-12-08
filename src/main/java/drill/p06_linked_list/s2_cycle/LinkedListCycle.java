package drill.p06_linked_list.s2_cycle;

import java.util.*;
import drill.common.*;

/*
 * Linked List Cycle  (Easy)
 * Pattern: Linked list  >  Fast and slow
 *
 * PROBLEM
 * Return true if the list has a cycle. O(1) extra memory: no set of visited nodes.
 *
 * NOTE
 * Return whether a cycle exists. Do not use a set. Stop when fast reaches null.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  3 -> 2 -> 0 -> -4, and -4 points back to the node at index 1
 *     Output: true
 *
 *   Example 2
 *     Input:  1 -> 2 -> 3 (ends in null)
 *     Output: false
 *
 * CONSTRAINTS
 *   - 0 <= number of nodes <= 10^4
 *   - -10^5 <= node.val <= 10^5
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
public class LinkedListCycle {
    public boolean hasCycle(ListNode head) {
        throw new UnsupportedOperationException("TODO");
    }
}
