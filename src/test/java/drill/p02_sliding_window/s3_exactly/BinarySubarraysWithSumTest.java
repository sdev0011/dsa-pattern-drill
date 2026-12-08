package drill.p02_sliding_window.s3_exactly;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class BinarySubarraysWithSumTest {
    @Test void example() { assertEquals(4, new BinarySubarraysWithSum().numSubarraysWithSum(new int[] {1, 0, 1, 0, 1}, 2)); }
    @Test void zeroGoal() { assertEquals(15, new BinarySubarraysWithSum().numSubarraysWithSum(new int[] {0, 0, 0, 0, 0}, 0)); }
    @Test void zeroGoalNoZeros() { assertEquals(0, new BinarySubarraysWithSum().numSubarraysWithSum(new int[] {1, 1, 1}, 0)); }
    @Test void whole() { assertEquals(1, new BinarySubarraysWithSum().numSubarraysWithSum(new int[] {1, 1, 1}, 3)); }
}
