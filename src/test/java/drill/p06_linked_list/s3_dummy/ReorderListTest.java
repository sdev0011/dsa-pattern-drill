package drill.p06_linked_list.s3_dummy;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class ReorderListTest {
    @Test void even() { ListNode h = ListNode.of(1, 2, 3, 4); new ReorderList().reorderList(h); assertArrayEquals(new int[] {1, 4, 2, 3}, ListNode.toArray(h)); }
    @Test void odd() { ListNode h = ListNode.of(1, 2, 3, 4, 5); new ReorderList().reorderList(h); assertArrayEquals(new int[] {1, 5, 2, 4, 3}, ListNode.toArray(h)); }
    @Test void single() { ListNode h = ListNode.of(1); new ReorderList().reorderList(h); assertArrayEquals(new int[] {1}, ListNode.toArray(h)); }
    @Test void two() { ListNode h = ListNode.of(1, 2); new ReorderList().reorderList(h); assertArrayEquals(new int[] {1, 2}, ListNode.toArray(h)); }
}
