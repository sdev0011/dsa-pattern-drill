package drill.p01_two_pointers.s3_ksum;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class FourSumTest {
    @Test void example() { Check.sameRowsAnyInner(Check.rows(new int[] {-2, -1, 1, 2}, new int[] {-2, 0, 0, 2}, new int[] {-1, 0, 0, 1}), new FourSum().fourSum(new int[] {1, 0, -1, 0, -2, 2}, 0)); }
    @Test void allSame() { Check.sameRowsAnyInner(Check.rows(new int[] {2, 2, 2, 2}), new FourSum().fourSum(new int[] {2, 2, 2, 2, 2}, 8)); }
    @Test void overflowIsNotAMatch() { assertTrue(new FourSum().fourSum(new int[] {1000000000, 1000000000, 1000000000, 1000000000}, -294967296).isEmpty()); }
    @Test void tooShort() { assertTrue(new FourSum().fourSum(new int[] {1, 2, 3}, 6).isEmpty()); }
}
