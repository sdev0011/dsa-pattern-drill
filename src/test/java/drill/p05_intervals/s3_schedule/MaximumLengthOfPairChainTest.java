package drill.p05_intervals.s3_schedule;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class MaximumLengthOfPairChainTest {
    @Test void example() { assertEquals(2, new MaximumLengthOfPairChain().findLongestChain(new int[][] {{1, 2}, {2, 3}, {3, 4}})); }
    @Test void anyOrder() { assertEquals(3, new MaximumLengthOfPairChain().findLongestChain(new int[][] {{1, 2}, {7, 8}, {4, 5}})); }
    @Test void single() { assertEquals(1, new MaximumLengthOfPairChain().findLongestChain(new int[][] {{1, 2}})); }
    @Test void longBlocker() { assertEquals(2, new MaximumLengthOfPairChain().findLongestChain(new int[][] {{1, 20}, {2, 3}, {4, 5}})); }
}
