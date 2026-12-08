package drill.p06_linked_list.s2_cycle;

import java.util.*;
import drill.common.*;

/*
 * Linked List Cycle II  (Medium)
 * Pattern: Linked list  >  Fast and slow
 *
 * PROBLEM
 * Given the head of a linked list, return the node where the cycle begins, or null if the
 * list has no cycle.
 *
 * Use O(1) extra memory and do not modify the list.
 *
 * HINT
 * Return the node where the cycle begins, or null. Second phase starts at the head, both
 * pointers move one step.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  3 -> 2 -> 0 -> -4, and -4 points back to the node at index 1
 *     Output: the node at index 1 (val 2)
 *     Explanation: After -4 the walk jumps back to the node holding 2, which is where
 *     the loop starts.
 *
 *   Example 2
 *     Input:  1 (ends in null)
 *     Output: null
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
public class LinkedListCycleII {
    public ListNode detectCycle(ListNode head) {
        throw new UnsupportedOperationException("TODO");
    }
}
