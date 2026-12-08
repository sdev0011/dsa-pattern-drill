package drill.p11_backtracking.s3_prune;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class NQueensTest {
    @Test void four() {
        List<List<String>> got = new NQueens().solveNQueens(4);
        Set<List<String>> expected = Set.of(List.of(".Q..", "...Q", "Q...", "..Q."), List.of("..Q.", "Q...", "...Q", ".Q.."));
        assertEquals(expected, new HashSet<>(got));
        assertEquals(2, got.size());
    }
    @Test void one() { assertEquals(List.of(List.of("Q")), new NQueens().solveNQueens(1)); }
    @Test void three() { assertTrue(new NQueens().solveNQueens(3).isEmpty()); }
    @Test void eight() { assertEquals(92, new NQueens().solveNQueens(8).size()); }
}
