package drill.p06_linked_list.s2_cycle;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class MiddleOfLinkedListTest {
    @Test void odd() { ListNode h = ListNode.of(1, 2, 3, 4, 5); assertSame(ListNode.nodeAt(h, 2), new MiddleOfLinkedList().middleNode(h)); }
    @Test void evenTakesSecond() { ListNode h = ListNode.of(1, 2, 3, 4, 5, 6); assertSame(ListNode.nodeAt(h, 3), new MiddleOfLinkedList().middleNode(h)); }
    @Test void single() { ListNode h = ListNode.of(1); assertSame(h, new MiddleOfLinkedList().middleNode(h)); }
    @Test void two() { ListNode h = ListNode.of(1, 2); assertSame(h.next, new MiddleOfLinkedList().middleNode(h)); }
}
