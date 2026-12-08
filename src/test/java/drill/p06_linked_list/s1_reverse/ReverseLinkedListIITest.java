package drill.p06_linked_list.s1_reverse;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class ReverseLinkedListIITest {
    @Test void example() { assertArrayEquals(new int[] {1, 4, 3, 2, 5}, ListNode.toArray(new ReverseLinkedListII().reverseBetween(ListNode.of(1, 2, 3, 4, 5), 2, 4))); }
    @Test void single() { assertArrayEquals(new int[] {5}, ListNode.toArray(new ReverseLinkedListII().reverseBetween(ListNode.of(5), 1, 1))); }
    @Test void fromHead() { assertArrayEquals(new int[] {3, 2, 1, 4}, ListNode.toArray(new ReverseLinkedListII().reverseBetween(ListNode.of(1, 2, 3, 4), 1, 3))); }
    @Test void whole() { assertArrayEquals(new int[] {2, 1}, ListNode.toArray(new ReverseLinkedListII().reverseBetween(ListNode.of(1, 2), 1, 2))); }
}
