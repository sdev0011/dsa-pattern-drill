package drill.p11_backtracking.s3_prune;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class WordSearchTest {
    private static char[][] board() { return new char[][] {"ABCE".toCharArray(), "SFCS".toCharArray(), "ADEE".toCharArray()}; }
    private static void check(boolean expected, String word) {
        char[][] b = board();
        assertEquals(expected, new WordSearch().exist(b, word));
        assertTrue(Arrays.deepEquals(board(), b), "board was not restored");
    }
    @Test void found() { check(true, "ABCCED"); }
    @Test void see() { check(true, "SEE"); }
    @Test void noReuse() { check(false, "ABCB"); }
    @Test void missingLetter() { check(false, "XYZ"); }
}
