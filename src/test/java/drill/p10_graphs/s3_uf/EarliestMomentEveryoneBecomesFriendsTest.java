package drill.p10_graphs.s3_uf;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class EarliestMomentEveryoneBecomesFriendsTest {
    @Test void example() { assertEquals(20190301, new EarliestMomentEveryoneBecomesFriends().earliestAcq(new int[][] {{20190101, 0, 1}, {20190104, 3, 4}, {20190107, 2, 3}, {20190211, 1, 5}, {20190224, 2, 4}, {20190301, 0, 3}, {20190312, 1, 2}, {20190322, 4, 5}}, 6)); }
    @Test void second() { assertEquals(3, new EarliestMomentEveryoneBecomesFriends().earliestAcq(new int[][] {{0, 2, 0}, {1, 0, 1}, {3, 0, 3}, {4, 1, 2}, {7, 3, 1}}, 4)); }
    @Test void never() { assertEquals(-1, new EarliestMomentEveryoneBecomesFriends().earliestAcq(new int[][] {{1, 0, 1}}, 3)); }
    @Test void unsortedLogs() { assertEquals(5, new EarliestMomentEveryoneBecomesFriends().earliestAcq(new int[][] {{5, 0, 1}, {1, 1, 2}}, 3)); }
}
