package drill.p04_binary_search.s2_answer;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class KokoEatingBananasTest {
    @Test void example() { assertEquals(4, new KokoEatingBananas().minEatingSpeed(new int[] {3, 6, 7, 11}, 8)); }
    @Test void tight() { assertEquals(30, new KokoEatingBananas().minEatingSpeed(new int[] {30, 11, 23, 4, 20}, 5)); }
    @Test void oneSpare() { assertEquals(23, new KokoEatingBananas().minEatingSpeed(new int[] {30, 11, 23, 4, 20}, 6)); }
    @Test void hugePile() { assertEquals(500_000_000, new KokoEatingBananas().minEatingSpeed(new int[] {1_000_000_000}, 2)); }
}
