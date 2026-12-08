package drill.p06_linked_list.s3_dummy;

import java.util.*;
import drill.common.*;

/*
 * Partition List  (Medium)
 * Pattern: Linked list  >  Dummy, merge, split
 *
 * Nodes less than x come before nodes greater or equal, stable. Two dummy lists, then join.
 *
 * CONTRACT
 * Rearrange so every node with val < x comes before every node with val >= x. Keep the
 * original relative order inside each group.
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
