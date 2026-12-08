package drill.p08_heap.s3_kway;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class MergeKSortedListsTest {
    @Test void example() { assertArrayEquals(new int[] {1, 1, 2, 3, 4, 4, 5, 6}, ListNode.toArray(new MergeKSortedLists().mergeKLists(new ListNode[] {ListNode.of(1, 4, 5), ListNode.of(1, 3, 4), ListNode.of(2, 6)}))); }
    @Test void noLists() { assertNull(new MergeKSortedLists().mergeKLists(new ListNode[] {})); }
    @Test void onlyEmptyLists() { assertNull(new MergeKSortedLists().mergeKLists(new ListNode[] {null, null})); }
    @Test void mixed() { assertArrayEquals(new int[] {-1, 0, 5}, ListNode.toArray(new MergeKSortedLists().mergeKLists(new ListNode[] {null, ListNode.of(-1, 5), ListNode.of(0)}))); }
}
