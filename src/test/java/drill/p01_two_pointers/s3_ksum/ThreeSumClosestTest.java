package drill.p01_two_pointers.s3_ksum;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class ThreeSumClosestTest {
    @Test void example() { assertEquals(2, new ThreeSumClosest().threeSumClosest(new int[] {-1, 2, 1, -4}, 1)); }
    @Test void zeros() { assertEquals(0, new ThreeSumClosest().threeSumClosest(new int[] {0, 0, 0}, 1)); }
    @Test void farTarget() { assertEquals(2, new ThreeSumClosest().threeSumClosest(new int[] {1, 1, 1, 0}, -100)); }
    @Test void closestAbove() { assertEquals(11, new ThreeSumClosest().threeSumClosest(new int[] {1, 2, 4, 8, 16}, 10)); }
    @Test void exactHit() { assertEquals(13, new ThreeSumClosest().threeSumClosest(new int[] {1, 2, 4, 8, 16}, 13)); }
}
