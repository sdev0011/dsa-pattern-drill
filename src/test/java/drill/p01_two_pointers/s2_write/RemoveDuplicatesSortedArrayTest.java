package drill.p01_two_pointers.s2_write;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class RemoveDuplicatesSortedArrayTest {
    @Test void example() { int[] a = {1, 1, 2}; int k = new RemoveDuplicatesSortedArray().removeDuplicates(a); assertArrayEquals(new int[] {1, 2}, Arrays.copyOf(a, k)); }
    @Test void longer() { int[] a = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4}; int k = new RemoveDuplicatesSortedArray().removeDuplicates(a); assertArrayEquals(new int[] {0, 1, 2, 3, 4}, Arrays.copyOf(a, k)); }
    @Test void single() { int[] a = {7}; assertEquals(1, new RemoveDuplicatesSortedArray().removeDuplicates(a)); }
    @Test void negatives() { int[] a = {-3, -3, -1, 0, 0}; int k = new RemoveDuplicatesSortedArray().removeDuplicates(a); assertArrayEquals(new int[] {-3, -1, 0}, Arrays.copyOf(a, k)); }
}
