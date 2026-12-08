package drill.p11_backtracking.s3_prune;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class SudokuSolverTest {
    private static char[][] parse(String... rows) { char[][] b = new char[9][]; for (int i = 0; i < 9; i++) b[i] = rows[i].toCharArray(); return b; }
    @Test void example() {
        char[][] b = parse("53..7....", "6..195...", ".98....6.", "8...6...3", "4..8.3..1", "7...2...6", ".6....28.", "...419..5", "....8..79");
        new SudokuSolver().solveSudoku(b);
        assertTrue(Arrays.deepEquals(parse("534678912", "672195348", "198342567", "859761423", "426853791", "713924856", "961537284", "287419635", "345286179"), b));
    }
    @Test void solutionIsValidAndKeepsGivens() {
        String[] givens = {"..9748...", "7........", ".2.1.9...", "..7...24.", ".64.1.59.", ".98...3..", "...8.3.2.", "........6", "...2759.."};
        char[][] b = parse(givens);
        new SudokuSolver().solveSudoku(b);
        for (int r = 0; r < 9; r++) for (int c = 0; c < 9; c++) {
            if (givens[r].charAt(c) != '.') assertEquals(givens[r].charAt(c), b[r][c], "a given digit was changed");
            assertTrue(b[r][c] >= '1' && b[r][c] <= '9', "cell left empty");
        }
        for (int i = 0; i < 9; i++) {
            Set<Character> row = new HashSet<>(), col = new HashSet<>(), box = new HashSet<>();
            for (int j = 0; j < 9; j++) {
                assertTrue(row.add(b[i][j]), "row " + i);
                assertTrue(col.add(b[j][i]), "col " + i);
                assertTrue(box.add(b[3 * (i / 3) + j / 3][3 * (i % 3) + j % 3]), "box " + i);
            }
        }
    }
}
