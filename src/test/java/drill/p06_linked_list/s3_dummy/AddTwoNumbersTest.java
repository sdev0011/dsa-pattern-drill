package drill.p06_linked_list.s3_dummy;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class AddTwoNumbersTest {
    @Test void example() { assertArrayEquals(new int[] {7, 0, 8}, ListNode.toArray(new AddTwoNumbers().addTwoNumbers(ListNode.of(2, 4, 3), ListNode.of(5, 6, 4)))); }
    @Test void zeros() { assertArrayEquals(new int[] {0}, ListNode.toArray(new AddTwoNumbers().addTwoNumbers(ListNode.of(0), ListNode.of(0)))); }
    @Test void finalCarry() { assertArrayEquals(new int[] {8, 9, 9, 9, 0, 0, 0, 1}, ListNode.toArray(new AddTwoNumbers().addTwoNumbers(ListNode.of(9, 9, 9, 9, 9, 9, 9), ListNode.of(9, 9, 9, 9)))); }
    @Test void carryOnly() { assertArrayEquals(new int[] {0, 1}, ListNode.toArray(new AddTwoNumbers().addTwoNumbers(ListNode.of(5), ListNode.of(5)))); }
}
