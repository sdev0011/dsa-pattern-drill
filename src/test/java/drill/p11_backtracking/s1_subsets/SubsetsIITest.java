package drill.p11_backtracking.s1_subsets;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class SubsetsIITest {
    @Test void example() { Check.sameRowsAnyInner(Check.rows(new int[] {}, new int[] {1}, new int[] {1, 2}, new int[] {1, 2, 2}, new int[] {2}, new int[] {2, 2}), new SubsetsII().subsetsWithDup(new int[] {1, 2, 2})); }
    @Test void single() { Check.sameRowsAnyInner(Check.rows(new int[] {}, new int[] {0}), new SubsetsII().subsetsWithDup(new int[] {0})); }
    @Test void unsortedInput() { assertEquals(10, new SubsetsII().subsetsWithDup(new int[] {4, 4, 4, 1, 4}).size()); }
}
