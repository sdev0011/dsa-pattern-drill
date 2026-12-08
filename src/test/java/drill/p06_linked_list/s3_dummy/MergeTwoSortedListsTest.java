package drill.p06_linked_list.s3_dummy;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class MergeTwoSortedListsTest {
    @Test void example() { assertArrayEquals(new int[] {1, 1, 2, 3, 4, 4}, ListNode.toArray(new MergeTwoSortedLists().mergeTwoLists(ListNode.of(1, 2, 4), ListNode.of(1, 3, 4)))); }
    @Test void bothEmpty() { assertNull(new MergeTwoSortedLists().mergeTwoLists(null, null)); }
    @Test void oneEmpty() { assertArrayEquals(new int[] {0}, ListNode.toArray(new MergeTwoSortedLists().mergeTwoLists(null, ListNode.of(0)))); }
    @Test void reusesNodes() {
        ListNode a = ListNode.of(1, 5), b = ListNode.of(2);
        Set<ListNode> original = Collections.newSetFromMap(new IdentityHashMap<>());
        for (ListNode n = a; n != null; n = n.next) original.add(n);
        for (ListNode n = b; n != null; n = n.next) original.add(n);
        for (ListNode n = new MergeTwoSortedLists().mergeTwoLists(a, b); n != null; n = n.next) assertTrue(original.contains(n), "new node allocated");
    }
}
