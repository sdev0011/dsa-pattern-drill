package drill.p13_greedy.s1_sortscan;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class HandOfStraightsTest {
    @Test void example() { assertTrue(new HandOfStraights().isNStraightHand(new int[] {1, 2, 3, 6, 2, 3, 4, 7, 8}, 3)); }
    @Test void wrongSize() { assertFalse(new HandOfStraights().isNStraightHand(new int[] {1, 2, 3, 4, 5}, 4)); }
    @Test void groupOfOne() { assertTrue(new HandOfStraights().isNStraightHand(new int[] {1}, 1)); }
    @Test void interleaved() { assertTrue(new HandOfStraights().isNStraightHand(new int[] {1, 1, 2, 2, 3, 3}, 3)); }
    @Test void gaps() { assertFalse(new HandOfStraights().isNStraightHand(new int[] {8, 10, 12}, 3)); }
}
