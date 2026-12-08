package drill.p16_long_prompts;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class MergedShipmentWindowTest {
    private static final long[][][] STREAMS = {{{1, 5}, {4, 2}}, {{1, 3}, {2, 4}}, {}};
    @Test void mergeIsStable() {
        assertTrue(Arrays.deepEquals(new long[][] {{1, 5, 0}, {1, 3, 1}, {2, 4, 1}, {4, 2, 0}}, new MergedShipmentWindow().merge(STREAMS)));
    }
    @Test void exact() { MergedShipmentWindow m = new MergedShipmentWindow(); assertArrayEquals(new int[] {1, 2}, m.longestExactSegment(m.merge(STREAMS), 7)); }
    @Test void longer() { MergedShipmentWindow m = new MergedShipmentWindow(); assertArrayEquals(new int[] {1, 3}, m.longestExactSegment(m.merge(STREAMS), 9)); }
    @Test void none() { MergedShipmentWindow m = new MergedShipmentWindow(); assertArrayEquals(new int[] {}, m.longestExactSegment(m.merge(STREAMS), 100)); }
    @Test void tieTakesEarliest() { assertArrayEquals(new int[] {0, 0}, new MergedShipmentWindow().longestExactSegment(new long[][] {{1, 2, 0}, {2, 2, 0}, {3, 2, 0}}, 2)); }
    @Test void secondSegmentAfterAMatch() { assertArrayEquals(new int[] {1, 3}, new MergedShipmentWindow().longestExactSegment(new long[][] {{1, 3, 0}, {2, 1, 0}, {3, 1, 0}, {4, 1, 0}}, 3)); }
    @Test void needs64Bits() { assertArrayEquals(new int[] {0, 1}, new MergedShipmentWindow().longestExactSegment(new long[][] {{1, 2_000_000_000, 0}, {2, 2_000_000_000, 0}}, 4_000_000_000L)); }
}
