package drill.p06_linked_list.s2_cycle;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class LinkedListCycleTest {
    @Test void cycle() { assertTrue(new LinkedListCycle().hasCycle(ListNode.withCycle(new int[] {3, 2, 0, -4}, 1))); }
    @Test void twoNodeCycle() { assertTrue(new LinkedListCycle().hasCycle(ListNode.withCycle(new int[] {1, 2}, 0))); }
    @Test void noCycle() { assertFalse(new LinkedListCycle().hasCycle(ListNode.of(1, 2, 3))); }
    @Test void empty() { assertFalse(new LinkedListCycle().hasCycle(null)); }
    @Test void selfLoop() { assertTrue(new LinkedListCycle().hasCycle(ListNode.withCycle(new int[] {1}, 0))); }
}
