package drill.p13_greedy.s2_reach;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class JumpGameIITest {
    @Test void example() { assertEquals(2, new JumpGameII().jump(new int[] {2, 3, 1, 1, 4})); }
    @Test void second() { assertEquals(2, new JumpGameII().jump(new int[] {2, 3, 0, 1, 4})); }
    @Test void single() { assertEquals(0, new JumpGameII().jump(new int[] {0})); }
    @Test void ones() { assertEquals(3, new JumpGameII().jump(new int[] {1, 1, 1, 1})); }
    @Test void large() { int[] a = new int[100_000]; Arrays.fill(a, 1); assertEquals(99_999, new JumpGameII().jump(a)); }
}
