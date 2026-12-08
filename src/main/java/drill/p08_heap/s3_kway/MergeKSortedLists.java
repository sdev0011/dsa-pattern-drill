package drill.p08_heap.s3_kway;

import java.util.*;
import drill.common.*;

/*
 * Merge K Sorted Lists  (Hard)
 * Pattern: Heaps  >  K-way merge
 *
 * PROBLEM
 * You are given an array of k linked lists, each sorted in ascending order (some may be
 * null). Merge them all into one sorted linked list and return its head, in O(N log k) time
 * where N is the total number of nodes.
 *
 * HINT
 * k linked lists, each sorted. Return one sorted list. Heap of list heads, or merge by
 * halves. State both: O(n log k) and O(n log k) with a better constant for the halving
 * merge.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  lists = [1 -> 4 -> 5, 1 -> 3 -> 4, 2 -> 6]
 *     Output: 1 -> 1 -> 2 -> 3 -> 4 -> 4 -> 5 -> 6
 *     Explanation: All values from the three lists, in sorted order.
 *
 *   Example 2
 *     Input:  lists = []
 *     Output: null
 *
 * CONSTRAINTS
 *   - 0 <= lists.length <= 10^4
 *   - 0 <= nodes in each list <= 500
 *   - -10^4 <= node.val <= 10^4
 *   - total nodes <= 10^4
 *
 * Target: O(n log k) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * The lists are not sorted. A heap does not fix that. Sort each list first and say the
 * extra cost.
 *   Which line of your code breaks?
 */
public class MergeKSortedLists {
    public ListNode mergeKLists(ListNode[] lists) {
        throw new UnsupportedOperationException("TODO");
    }
}
