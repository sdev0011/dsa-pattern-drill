package drill.p11_backtracking.s2_perm;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class AllPathsFromSourceToTargetTest {
    @Test void example() { Check.sameRows(Check.rows(new int[] {0, 1, 3}, new int[] {0, 2, 3}), new AllPathsFromSourceToTarget().allPathsSourceTarget(new int[][] {{1, 2}, {3}, {3}, {}})); }
    @Test void five() {
        Check.sameRows(Check.rows(new int[] {0, 4}, new int[] {0, 3, 4}, new int[] {0, 1, 3, 4}, new int[] {0, 1, 2, 3, 4}, new int[] {0, 1, 4}),
            new AllPathsFromSourceToTarget().allPathsSourceTarget(new int[][] {{4, 3, 1}, {3, 2, 4}, {3}, {4}, {}}));
    }
}
