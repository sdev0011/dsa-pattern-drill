package drill.p11_backtracking.s1_subsets;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class CombinationSumTest {
    @Test void example() { Check.sameRowsAnyInner(Check.rows(new int[] {2, 2, 3}, new int[] {7}), new CombinationSum().combinationSum(new int[] {2, 3, 6, 7}, 7)); }
    @Test void second() { Check.sameRowsAnyInner(Check.rows(new int[] {2, 2, 2, 2}, new int[] {2, 3, 3}, new int[] {3, 5}), new CombinationSum().combinationSum(new int[] {2, 3, 5}, 8)); }
    @Test void none() { assertTrue(new CombinationSum().combinationSum(new int[] {2}, 1).isEmpty()); }
}
