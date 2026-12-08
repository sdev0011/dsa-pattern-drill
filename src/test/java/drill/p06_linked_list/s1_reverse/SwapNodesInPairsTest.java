package drill.p06_linked_list.s1_reverse;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class SwapNodesInPairsTest {
    @Test void example() { assertArrayEquals(new int[] {2, 1, 4, 3}, ListNode.toArray(new SwapNodesInPairs().swapPairs(ListNode.of(1, 2, 3, 4)))); }
    @Test void odd() { assertArrayEquals(new int[] {2, 1, 3}, ListNode.toArray(new SwapNodesInPairs().swapPairs(ListNode.of(1, 2, 3)))); }
    @Test void empty() { assertNull(new SwapNodesInPairs().swapPairs(null)); }
    @Test void rewiresNotValues() {
        ListNode head = ListNode.of(1, 2), second = head.next;
        assertSame(second, new SwapNodesInPairs().swapPairs(head));
    }
}
