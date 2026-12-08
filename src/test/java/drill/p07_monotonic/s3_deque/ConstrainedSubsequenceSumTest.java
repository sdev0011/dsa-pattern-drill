package drill.p07_monotonic.s3_deque;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class ConstrainedSubsequenceSumTest {
    @Test void example() { assertEquals(37, new ConstrainedSubsequenceSum().constrainedSubsetSum(new int[] {10, 2, -10, 5, 20}, 2)); }
    @Test void allNegative() { assertEquals(-1, new ConstrainedSubsequenceSum().constrainedSubsetSum(new int[] {-1, -2, -3}, 1)); }
    @Test void skipNegatives() { assertEquals(23, new ConstrainedSubsequenceSum().constrainedSubsetSum(new int[] {10, -2, -10, -5, 20}, 2)); }
    @Test void bridgeThroughNegatives() { assertEquals(18, new ConstrainedSubsequenceSum().constrainedSubsetSum(new int[] {10, -1, -1, 10}, 1)); }
}
