package drill.p07_monotonic.s3_deque;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class JumpGameVITest {
    @Test void example() { assertEquals(7, new JumpGameVI().maxResult(new int[] {1, -1, -2, 4, -7, 3}, 2)); }
    @Test void second() { assertEquals(17, new JumpGameVI().maxResult(new int[] {10, -5, -2, 4, 0, 3}, 3)); }
    @Test void forcedNegatives() { assertEquals(0, new JumpGameVI().maxResult(new int[] {1, -5, -20, 4, -1, 3, -6, -3}, 2)); }
    @Test void single() { assertEquals(5, new JumpGameVI().maxResult(new int[] {5}, 3)); }
}
