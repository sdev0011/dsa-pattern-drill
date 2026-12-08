package drill.p16_long_prompts;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class AisleStacksTest {
    @Test void bothOnOneArray() {
        int[] h = {2, 1, 5, 6, 2, 3}, copy = h.clone();
        AisleStacks a = new AisleStacks();
        assertEquals(10, a.largestRectangle(h));
        assertArrayEquals(copy, h, "heights were modified");
        assertArrayEquals(new int[] {5, 6, 6, 6}, a.windowMax(h, 3));
    }
    @Test void equalHeights() { assertEquals(9, new AisleStacks().largestRectangle(new int[] {3, 3, 3})); }
    @Test void areaNeeds64Bits() { assertEquals(3_000_000_000L, new AisleStacks().largestRectangle(new int[] {1_000_000_000, 1_000_000_000, 1_000_000_000})); }
    @Test void windowOfOne() { assertArrayEquals(new int[] {4, 0, 7}, new AisleStacks().windowMax(new int[] {4, 0, 7}, 1)); }
    @Test void wholeArrayWindow() { assertArrayEquals(new int[] {9}, new AisleStacks().windowMax(new int[] {1, 9, 2}, 3)); }
}
