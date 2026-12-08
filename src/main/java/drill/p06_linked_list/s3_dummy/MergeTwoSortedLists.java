package drill.p06_linked_list.s3_dummy;

import java.util.*;
import drill.common.*;

/*
 * Merge Two Sorted Lists  (Easy)
 * Pattern: Linked list  >  Dummy, merge, split
 *
 * PROBLEM
 * Both lists are sorted ascending. Splice their existing nodes into one sorted list (do not
 * allocate a node per value; the tests check node identity).
 *
 * NOTE
 * Splicing existing nodes, not allocating a new node per value. Dummy tail.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  a = 1 -> 2 -> 4, b = 1 -> 3 -> 4
 *     Output: 1 -> 1 -> 2 -> 3 -> 4 -> 4
 *
 *   Example 2
 *     Input:  a = (empty), b = 0
 *     Output: 0
 *
 * CONSTRAINTS
 *   - 0 <= nodes in each list <= 50
 *   - -100 <= node.val <= 100
 *   - both lists are sorted in non-decreasing order
 *
 * Target: O(n + m) time, O(1) extra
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
public class MergeTwoSortedLists {
    public ListNode mergeTwoLists(ListNode a, ListNode b) {
        throw new UnsupportedOperationException("TODO");
    }
}
