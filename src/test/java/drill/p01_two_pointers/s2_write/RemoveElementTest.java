package drill.p01_two_pointers.s2_write;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class RemoveElementTest {
    @Test void example() { int[] a = {3, 2, 2, 3}; int k = new RemoveElement().removeElement(a, 3); assertEquals(2, k); Check.sameInts(new int[] {2, 2}, Arrays.copyOf(a, k)); }
    @Test void longer() { int[] a = {0, 1, 2, 2, 3, 0, 4, 2}; int k = new RemoveElement().removeElement(a, 2); assertEquals(5, k); Check.sameInts(new int[] {0, 1, 4, 0, 3}, Arrays.copyOf(a, k)); }
    @Test void removeAll() { int[] a = {1, 1}; assertEquals(0, new RemoveElement().removeElement(a, 1)); }
    @Test void empty() { assertEquals(0, new RemoveElement().removeElement(new int[] {}, 1)); }
}
