package drill.p06_linked_list.s2_cycle;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class FindTheDuplicateNumberTest {
    private static void check(int expected, int[] a) { int[] copy = a.clone(); assertEquals(expected, new FindTheDuplicateNumber().findDuplicate(a)); assertArrayEquals(copy, a, "nums was modified"); }
    @Test void example() { check(2, new int[] {1, 3, 4, 2, 2}); }
    @Test void second() { check(3, new int[] {3, 1, 3, 4, 2}); }
    @Test void manyCopies() { check(3, new int[] {3, 3, 3, 3, 3}); }
    @Test void atFront() { check(1, new int[] {1, 1}); }
}
