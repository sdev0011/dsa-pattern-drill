package drill.p14_strings.s1_trie;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class ImplementTrieTest {
    @Test void example() {
        ImplementTrie t = new ImplementTrie();
        t.insert("apple");
        assertTrue(t.search("apple")); assertFalse(t.search("app")); assertTrue(t.startsWith("app"));
        t.insert("app");
        assertTrue(t.search("app"));
    }
    @Test void prefixLongerThanWords() { ImplementTrie t = new ImplementTrie(); t.insert("a"); assertFalse(t.startsWith("ab")); assertFalse(t.search("ab")); }
}
