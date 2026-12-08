package drill.p10_graphs.s1_bfs;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class WordLadderTest {
    @Test void example() { assertEquals(5, new WordLadder().ladderLength("hit", "cog", List.of("hot", "dot", "dog", "lot", "log", "cog"))); }
    @Test void endMissing() { assertEquals(0, new WordLadder().ladderLength("hit", "cog", List.of("hot", "dot", "dog", "lot", "log"))); }
    @Test void oneStep() { assertEquals(2, new WordLadder().ladderLength("a", "c", List.of("a", "b", "c"))); }
    @Test void disconnected() { assertEquals(0, new WordLadder().ladderLength("abc", "xyz", List.of("abd", "xyz"))); }
}
