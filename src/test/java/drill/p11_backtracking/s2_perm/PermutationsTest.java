package drill.p11_backtracking.s2_perm;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class PermutationsTest {
    @Test void three() { Check.sameRows(Check.rows(new int[] {1, 2, 3}, new int[] {1, 3, 2}, new int[] {2, 1, 3}, new int[] {2, 3, 1}, new int[] {3, 1, 2}, new int[] {3, 2, 1}), new Permutations().permute(new int[] {1, 2, 3})); }
    @Test void two() { Check.sameRows(Check.rows(new int[] {0, 1}, new int[] {1, 0}), new Permutations().permute(new int[] {0, 1})); }
    @Test void one() { Check.sameRows(Check.rows(new int[] {1}), new Permutations().permute(new int[] {1})); }
}
