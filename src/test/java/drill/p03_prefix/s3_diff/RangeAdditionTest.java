package drill.p03_prefix.s3_diff;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class RangeAdditionTest {
    @Test void example() { assertArrayEquals(new int[] {-2, 0, 3, 5, 3}, new RangeAddition().getModifiedArray(5, new int[][] {{1, 3, 2}, {2, 4, 3}, {0, 2, -2}})); }
    @Test void endsAtLastIndex() { assertArrayEquals(new int[] {0, 0, 4}, new RangeAddition().getModifiedArray(3, new int[][] {{2, 2, 4}})); }
    @Test void noUpdates() { assertArrayEquals(new int[] {0, 0}, new RangeAddition().getModifiedArray(2, new int[][] {})); }
}
