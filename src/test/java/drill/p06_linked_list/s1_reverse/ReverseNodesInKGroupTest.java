package drill.p06_linked_list.s1_reverse;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class ReverseNodesInKGroupTest {
    @Test void pairs() { assertArrayEquals(new int[] {2, 1, 4, 3, 5}, ListNode.toArray(new ReverseNodesInKGroup().reverseKGroup(ListNode.of(1, 2, 3, 4, 5), 2))); }
    @Test void triples() { assertArrayEquals(new int[] {3, 2, 1, 4, 5}, ListNode.toArray(new ReverseNodesInKGroup().reverseKGroup(ListNode.of(1, 2, 3, 4, 5), 3))); }
    @Test void kOne() { assertArrayEquals(new int[] {1, 2, 3}, ListNode.toArray(new ReverseNodesInKGroup().reverseKGroup(ListNode.of(1, 2, 3), 1))); }
    @Test void exact() { assertArrayEquals(new int[] {4, 3, 2, 1}, ListNode.toArray(new ReverseNodesInKGroup().reverseKGroup(ListNode.of(1, 2, 3, 4), 4))); }
}
