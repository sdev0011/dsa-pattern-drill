package drill.p01_two_pointers.s2_write;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class RemoveDuplicatesIITest {
    @Test void example() { int[] a = {1, 1, 1, 2, 2, 3}; int k = new RemoveDuplicatesII().removeDuplicates(a); assertArrayEquals(new int[] {1, 1, 2, 2, 3}, Arrays.copyOf(a, k)); }
    @Test void longer() { int[] a = {0, 0, 1, 1, 1, 1, 2, 3, 3}; int k = new RemoveDuplicatesII().removeDuplicates(a); assertArrayEquals(new int[] {0, 0, 1, 1, 2, 3, 3}, Arrays.copyOf(a, k)); }
    @Test void short2() { int[] a = {5, 5}; assertEquals(2, new RemoveDuplicatesII().removeDuplicates(a)); }
    @Test void allSame() { int[] a = {2, 2, 2, 2}; int k = new RemoveDuplicatesII().removeDuplicates(a); assertArrayEquals(new int[] {2, 2}, Arrays.copyOf(a, k)); }
}
