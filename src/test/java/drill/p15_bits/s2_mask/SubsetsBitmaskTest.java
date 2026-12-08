package drill.p15_bits.s2_mask;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class SubsetsBitmaskTest {
    @Test void three() { Check.sameRowsAnyInner(Check.rows(new int[] {}, new int[] {1}, new int[] {2}, new int[] {3}, new int[] {1, 2}, new int[] {1, 3}, new int[] {2, 3}, new int[] {1, 2, 3}), new SubsetsBitmask().subsets(new int[] {1, 2, 3})); }
    @Test void empty() { Check.sameRowsAnyInner(Check.rows(new int[] {}), new SubsetsBitmask().subsets(new int[] {})); }
    @Test void count() { assertEquals(1 << 15, new SubsetsBitmask().subsets(new int[] {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14}).size()); }
}
