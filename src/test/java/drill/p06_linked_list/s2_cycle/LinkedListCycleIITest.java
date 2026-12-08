package drill.p06_linked_list.s2_cycle;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class LinkedListCycleIITest {
    @Test void middleEntry() { ListNode h = ListNode.withCycle(new int[] {3, 2, 0, -4}, 1); assertSame(ListNode.nodeAt(h, 1), new LinkedListCycleII().detectCycle(h)); }
    @Test void headEntry() { ListNode h = ListNode.withCycle(new int[] {1, 2}, 0); assertSame(h, new LinkedListCycleII().detectCycle(h)); }
    @Test void none() { assertNull(new LinkedListCycleII().detectCycle(ListNode.of(1))); }
    @Test void longTail() { ListNode h = ListNode.withCycle(new int[] {1, 2, 3, 4, 5, 6, 7}, 5); assertSame(ListNode.nodeAt(h, 5), new LinkedListCycleII().detectCycle(h)); }
}
