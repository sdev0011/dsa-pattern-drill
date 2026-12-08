package drill.p14_strings.s1_trie;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class WordSearchIITest {
    private static char[][] grid(String... rows) { char[][] g = new char[rows.length][]; for (int i = 0; i < rows.length; i++) g[i] = rows[i].toCharArray(); return g; }
    @Test void example() {
        char[][] b = grid("oaan", "etae", "ihkr", "iflv");
        Check.sameStrings(List.of("eat", "oath"), new WordSearchII().findWords(b, new String[] {"oath", "pea", "eat", "rain"}));
        assertTrue(Arrays.deepEquals(grid("oaan", "etae", "ihkr", "iflv"), b), "board was not restored");
    }
    @Test void none() { Check.sameStrings(List.of(), new WordSearchII().findWords(grid("ab", "cd"), new String[] {"abcb"})); }
    @Test void foundOnceEvenIfTraceableTwice() { Check.sameStrings(List.of("a"), new WordSearchII().findWords(grid("aa"), new String[] {"a", "aaa"})); }
}
