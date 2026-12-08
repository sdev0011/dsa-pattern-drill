package drill.p06_linked_list.s3_dummy;

import java.util.*;
import drill.common.*;

/*
 * Partition List  (Medium)
 * Pattern: Linked list  >  Dummy, merge, split
 *
 * PROBLEM
 * Rearrange so every node with val < x comes before every node with val >= x. Keep the
 * original relative order inside each group.
 *
 * NOTE
 * Nodes less than x come before nodes greater or equal, stable. Two dummy lists, then join.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  1 -> 4 -> 3 -> 2 -> 5 -> 2, x = 3
 *     Output: 1 -> 2 -> 2 -> 4 -> 3 -> 5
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
