package drill.p06_linked_list.s1_reverse;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class ReverseLinkedListTest {
    @Test void example() { assertArrayEquals(new int[] {5, 4, 3, 2, 1}, ListNode.toArray(new ReverseLinkedList().reverseList(ListNode.of(1, 2, 3, 4, 5)))); }
    @Test void two() { assertArrayEquals(new int[] {2, 1}, ListNode.toArray(new ReverseLinkedList().reverseList(ListNode.of(1, 2)))); }
    @Test void empty() { assertNull(new ReverseLinkedList().reverseList(null)); }
    @Test void single() { assertArrayEquals(new int[] {7}, ListNode.toArray(new ReverseLinkedList().reverseList(ListNode.of(7)))); }
}
