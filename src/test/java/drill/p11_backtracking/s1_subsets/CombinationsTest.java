package drill.p11_backtracking.s1_subsets;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class CombinationsTest {
    @Test void example() { Check.sameRowsAnyInner(Check.rows(new int[] {1, 2}, new int[] {1, 3}, new int[] {1, 4}, new int[] {2, 3}, new int[] {2, 4}, new int[] {3, 4}), new Combinations().combine(4, 2)); }
    @Test void one() { Check.sameRowsAnyInner(Check.rows(new int[] {1}), new Combinations().combine(1, 1)); }
    @Test void all() { Check.sameRowsAnyInner(Check.rows(new int[] {1, 2, 3, 4, 5}), new Combinations().combine(5, 5)); }
    @Test void count() { assertEquals(120, new Combinations().combine(10, 3).size()); }
}
