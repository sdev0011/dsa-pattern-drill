package drill.p16_long_prompts;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class DeviceFraudRingsTest {
    private static final int[][] EVENTS = {{1, 100, 10}, {2, 100, 20}, {3, 200, 30}, {2, 200, 15}, {4, 300, 5}, {1, 100, 40}};
    @Test void two() { assertArrayEquals(new long[] {5, -1}, new DeviceFraudRings().shortestWindows(EVENTS, 2)); }
    @Test void three() { assertArrayEquals(new long[] {20, -1}, new DeviceFraudRings().shortestWindows(EVENTS, 3)); }
    @Test void oneUserCountsOnce() { assertArrayEquals(new long[] {-1}, new DeviceFraudRings().shortestWindows(new int[][] {{7, 1, 1}, {7, 1, 2}, {7, 1, 3}}, 2)); }
    @Test void sameMoment() { assertArrayEquals(new long[] {0}, new DeviceFraudRings().shortestWindows(new int[][] {{5, 9, 100}, {6, 9, 100}}, 2)); }
    @Test void bigSharedDevice() {
        int[][] ev = new int[50_000][];
        for (int i = 0; i < ev.length; i++) ev[i] = new int[] {i, 1, i};
        assertArrayEquals(new long[] {1}, new DeviceFraudRings().shortestWindows(ev, 2));
    }
}
