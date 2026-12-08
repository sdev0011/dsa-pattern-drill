package drill.p08_heap.s1_topk;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class KClosestPointsToOriginTest {
    @Test void example() { Check.samePairs(new int[][] {{-2, 2}}, Arrays.asList(new KClosestPointsToOrigin().kClosest(new int[][] {{1, 3}, {-2, 2}}, 1))); }
    @Test void two() { Check.samePairs(new int[][] {{3, 3}, {-2, 4}}, Arrays.asList(new KClosestPointsToOrigin().kClosest(new int[][] {{3, 3}, {5, -1}, {-2, 4}}, 2))); }
    @Test void all() { Check.samePairs(new int[][] {{0, 1}, {1, 0}}, Arrays.asList(new KClosestPointsToOrigin().kClosest(new int[][] {{0, 1}, {1, 0}}, 2))); }
}
