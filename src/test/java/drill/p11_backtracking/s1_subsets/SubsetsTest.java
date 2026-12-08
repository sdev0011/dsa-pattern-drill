package drill.p11_backtracking.s1_subsets;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class SubsetsTest {
    @Test void three() { Check.sameRowsAnyInner(Check.rows(new int[] {}, new int[] {1}, new int[] {2}, new int[] {3}, new int[] {1, 2}, new int[] {1, 3}, new int[] {2, 3}, new int[] {1, 2, 3}), new Subsets().subsets(new int[] {1, 2, 3})); }
    @Test void one() { Check.sameRowsAnyInner(Check.rows(new int[] {}, new int[] {0}), new Subsets().subsets(new int[] {0})); }
    @Test void count() { assertEquals(1024, new Subsets().subsets(new int[] {0, 1, 2, 3, 4, 5, 6, 7, 8, 9}).size()); }
}
