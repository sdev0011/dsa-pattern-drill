package drill.p06_linked_list.s3_dummy;

import java.util.*;
import drill.common.*;

/*
 * Reorder List  (Medium)
 * Pattern: Linked list  >  Dummy, merge, split
 *
 * PROBLEM
 * Given a list L0 -> L1 -> ... -> Ln-1 -> Ln, reorder it in place to L0 -> Ln -> L1 -> Ln-1
 * -> L2 -> Ln-2 -> ...
 *
 * Change links, not values, and use O(1) extra memory. The method returns nothing.
 *
 * HINT
 * L0, Ln, L1, Ln-1, ... in place. Middle, reverse the right half, then alternate. Do not
 * use an array unless you are explaining the slow way.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  1 -> 2 -> 3 -> 4
 *     After:  1 -> 4 -> 2 -> 3
 *     Explanation: Take from the front, then from the back, alternately: 1, 4, 2, 3.
 *
 *   Example 2
 *     Input:  1 -> 2 -> 3 -> 4 -> 5
 *     After:  1 -> 5 -> 2 -> 4 -> 3
 *
 * CONSTRAINTS
 *   - 1 <= number of nodes <= 5 * 10^4
 *   - 1 <= node.val <= 1000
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
public class ReorderList {
    public void reorderList(ListNode head) {
        throw new UnsupportedOperationException("TODO");
    }
}
