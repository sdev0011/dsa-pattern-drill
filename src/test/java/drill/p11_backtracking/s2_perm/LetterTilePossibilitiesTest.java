package drill.p11_backtracking.s2_perm;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class LetterTilePossibilitiesTest {
    @Test void example() { assertEquals(8, new LetterTilePossibilities().numTilePossibilities("AAB")); }
    @Test void longer() { assertEquals(188, new LetterTilePossibilities().numTilePossibilities("AAABBC")); }
    @Test void single() { assertEquals(1, new LetterTilePossibilities().numTilePossibilities("V")); }
}
