package drill.p11_backtracking.s2_perm;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class PermutationsIITest {
    @Test void example() { Check.sameRows(Check.rows(new int[] {1, 1, 2}, new int[] {1, 2, 1}, new int[] {2, 1, 1}), new PermutationsII().permuteUnique(new int[] {1, 1, 2})); }
    @Test void distinct() { assertEquals(6, new PermutationsII().permuteUnique(new int[] {1, 2, 3}).size()); }
    @Test void twoPairs() { Check.sameRows(Check.rows(new int[] {1, 1, 2, 2}, new int[] {1, 2, 1, 2}, new int[] {1, 2, 2, 1}, new int[] {2, 1, 1, 2}, new int[] {2, 1, 2, 1}, new int[] {2, 2, 1, 1}), new PermutationsII().permuteUnique(new int[] {2, 2, 1, 1})); }
}
