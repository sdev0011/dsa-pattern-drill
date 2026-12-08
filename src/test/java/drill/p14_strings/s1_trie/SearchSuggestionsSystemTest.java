package drill.p14_strings.s1_trie;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class SearchSuggestionsSystemTest {
    @Test void example() {
        List<String> m = List.of("mobile", "moneypot", "monitor"), mo = List.of("mouse", "mousepad");
        assertEquals(List.of(m, m, mo, mo, mo), new SearchSuggestionsSystem().suggestedProducts(new String[] {"mobile", "mouse", "moneypot", "monitor", "mousepad"}, "mouse"));
    }
    @Test void noMatches() { assertEquals(List.of(List.of(), List.of(), List.of()), new SearchSuggestionsSystem().suggestedProducts(new String[] {"havana"}, "tat")); }
    @Test void matchesThenNone() { assertEquals(List.of(List.of("havana"), List.of()), new SearchSuggestionsSystem().suggestedProducts(new String[] {"havana"}, "hx")); }
}
