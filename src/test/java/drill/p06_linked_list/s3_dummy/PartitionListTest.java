package drill.p06_linked_list.s3_dummy;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class PartitionListTest {
    @Test void example() { assertArrayEquals(new int[] {1, 2, 2, 4, 3, 5}, ListNode.toArray(new PartitionList().partition(ListNode.of(1, 4, 3, 2, 5, 2), 3))); }
    @Test void two() { assertArrayEquals(new int[] {1, 2}, ListNode.toArray(new PartitionList().partition(ListNode.of(2, 1), 2))); }
    @Test void empty() { assertNull(new PartitionList().partition(null, 0)); }
    @Test void allLess() { assertArrayEquals(new int[] {3, 1, 2}, ListNode.toArray(new PartitionList().partition(ListNode.of(3, 1, 2), 9))); }
}
