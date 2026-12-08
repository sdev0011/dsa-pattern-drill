package drill.p14_strings.s1_trie;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class ReplaceWordsTest {
    @Test void example() { assertEquals("the cat was rat by the bat", new ReplaceWords().replaceWords(List.of("cat", "bat", "rat"), "the cattle was rattled by the battery")); }
    @Test void single() { assertEquals("a a b c", new ReplaceWords().replaceWords(List.of("a", "b", "c"), "aadsfasf absbs bbab cadsfafs")); }
    @Test void shortestRootWins() { assertEquals("a", new ReplaceWords().replaceWords(List.of("a", "aa", "aaa"), "aaaa")); }
    @Test void shortestEvenIfInsertedLater() { assertEquals("cat", new ReplaceWords().replaceWords(List.of("catt", "cat"), "cattle")); }
}
