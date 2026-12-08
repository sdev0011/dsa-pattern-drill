package drill.p12_dp.s1_linear;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class PartitionEqualSubsetSumTest {
    @Test void example() { assertTrue(new PartitionEqualSubsetSum().canPartition(new int[] {1, 5, 11, 5})); }
    @Test void no() { assertFalse(new PartitionEqualSubsetSum().canPartition(new int[] {1, 2, 3, 5})); }
    @Test void pair() { assertTrue(new PartitionEqualSubsetSum().canPartition(new int[] {1, 1})); }
    @Test void evenTotalStillNo() { assertFalse(new PartitionEqualSubsetSum().canPartition(new int[] {2, 2, 3, 5})); }
    @Test void upwardLoopWouldReuse() { assertFalse(new PartitionEqualSubsetSum().canPartition(new int[] {1, 3})); }
}
