package drill.p01_two_pointers.s3_ksum;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class ThreeSumTest {
    @Test void example() { Check.sameRowsAnyInner(Check.rows(new int[] {-1, -1, 2}, new int[] {-1, 0, 1}), new ThreeSum().threeSum(new int[] {-1, 0, 1, 2, -1, -4})); }
    @Test void none() { assertTrue(new ThreeSum().threeSum(new int[] {0, 1, 1}).isEmpty()); }
    @Test void zerosOnce() { Check.sameRowsAnyInner(Check.rows(new int[] {0, 0, 0}), new ThreeSum().threeSum(new int[] {0, 0, 0, 0})); }
    @Test void manyDuplicates() { Check.sameRowsAnyInner(Check.rows(new int[] {-2, 0, 2}, new int[] {-2, 1, 1}), new ThreeSum().threeSum(new int[] {-2, 0, 1, 1, 2, 2, -2})); }
}
