package drill.p03_prefix.s3_diff;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class CarPoolingTest {
    @Test void overCapacity() { assertFalse(new CarPooling().carPooling(new int[][] {{2, 1, 5}, {3, 3, 7}}, 4)); }
    @Test void fits() { assertTrue(new CarPooling().carPooling(new int[][] {{2, 1, 5}, {3, 3, 7}}, 5)); }
    @Test void dropOffBeforePickUp() { assertTrue(new CarPooling().carPooling(new int[][] {{2, 1, 5}, {3, 5, 7}}, 3)); }
    @Test void sparseFarLocations() { assertFalse(new CarPooling().carPooling(new int[][] {{3, 2, 1_000_000_000}, {4, 999_999_999, 1_000_000_000}}, 6)); }
}
