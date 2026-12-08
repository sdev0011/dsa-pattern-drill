package drill.p16_long_prompts;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class PackerScheduleTest {
    private static final int[][] TOUCHING = {{1, 4}, {4, 6}, {5, 7}, {7, 9}};
    private static final int[][] LONG_FIRST = {{0, 10}, {1, 2}, {3, 4}, {5, 6}};
    @Test void onePackerTouchingIsFine() { assertEquals(3, new PackerSchedule().maxOrdersOnePacker(TOUCHING)); }
    @Test void packersTouchConflicts() { assertEquals(2, new PackerSchedule().minPackers(TOUCHING)); }
    @Test void sortByStartIsWrong() { assertEquals(3, new PackerSchedule().maxOrdersOnePacker(LONG_FIRST)); }
    @Test void packersForLongFirst() { assertEquals(2, new PackerSchedule().minPackers(LONG_FIRST)); }
    @Test void sameMinuteTouchNeedsTwo() { assertEquals(2, new PackerSchedule().minPackers(new int[][] {{1, 3}, {3, 5}})); }
    @Test void empty() { assertEquals(0, new PackerSchedule().maxOrdersOnePacker(new int[][] {})); assertEquals(0, new PackerSchedule().minPackers(new int[][] {})); }
}
