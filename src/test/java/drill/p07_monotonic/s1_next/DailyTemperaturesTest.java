package drill.p07_monotonic.s1_next;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class DailyTemperaturesTest {
    @Test void example() { assertArrayEquals(new int[] {1, 1, 4, 2, 1, 1, 0, 0}, new DailyTemperatures().dailyTemperatures(new int[] {73, 74, 75, 71, 69, 72, 76, 73})); }
    @Test void rising() { assertArrayEquals(new int[] {1, 1, 1, 0}, new DailyTemperatures().dailyTemperatures(new int[] {30, 40, 50, 60})); }
    @Test void equalIsNotWarmer() { assertArrayEquals(new int[] {0, 0}, new DailyTemperatures().dailyTemperatures(new int[] {50, 50})); }
    @Test void falling() { assertArrayEquals(new int[] {0, 0, 0}, new DailyTemperatures().dailyTemperatures(new int[] {90, 60, 30})); }
}
