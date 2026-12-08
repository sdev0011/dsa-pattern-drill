package drill.p10_graphs.s2_topo;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class AlienDictionaryTest {
    private static void assertValid(String[] words, String order) {
        Set<Character> letters = new TreeSet<>();
        for (String w : words) for (char c : w.toCharArray()) letters.add(c);
        assertEquals(letters.size(), order.length(), "every letter exactly once");
        for (char c : letters) assertTrue(order.indexOf(c) >= 0, "missing " + c);
        for (int i = 0; i + 1 < words.length; i++) {
            String a = words[i], b = words[i + 1];
            for (int j = 0; j < Math.min(a.length(), b.length()); j++)
                if (a.charAt(j) != b.charAt(j)) { assertTrue(order.indexOf(a.charAt(j)) < order.indexOf(b.charAt(j))); break; }
        }
    }
    @Test void example() { assertEquals("wertf", new AlienDictionary().alienOrder(new String[] {"wrt", "wrf", "er", "ett", "rftt"})); }
    @Test void two() { assertEquals("zx", new AlienDictionary().alienOrder(new String[] {"z", "x"})); }
    @Test void cycle() { assertEquals("", new AlienDictionary().alienOrder(new String[] {"z", "x", "z"})); }
    @Test void prefixAfterWord() { assertEquals("", new AlienDictionary().alienOrder(new String[] {"abc", "ab"})); }
    @Test void severalValidOrders() { String[] w = {"ab", "adc"}; assertValid(w, new AlienDictionary().alienOrder(w)); }
}
