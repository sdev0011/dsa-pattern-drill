package drill.p04_binary_search.s2_answer;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class AggressiveCowsTest {
    @Test void classic() { assertEquals(3, new AggressiveCows().maxMinGap(new int[] {1, 2, 8, 4, 9}, 3)); }
    @Test void second() { assertEquals(3, new AggressiveCows().maxMinGap(new int[] {1, 2, 3, 4, 7}, 3)); }
    @Test void twoLockersSpanEverything() { assertEquals(999_999_999, new AggressiveCows().maxMinGap(new int[] {5, 4, 3, 2, 1, 1_000_000_000}, 2)); }
    @Test void everyPosition() { assertEquals(1, new AggressiveCows().maxMinGap(new int[] {1, 2, 3}, 3)); }
}
