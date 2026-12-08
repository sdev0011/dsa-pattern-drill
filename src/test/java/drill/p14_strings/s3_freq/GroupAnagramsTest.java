package drill.p14_strings.s3_freq;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class GroupAnagramsTest {
    private static void same(List<List<String>> expected, List<List<String>> actual) {
        List<String> e = new ArrayList<>(), a = new ArrayList<>();
        for (List<String> g : expected) { List<String> c = new ArrayList<>(g); Collections.sort(c); e.add(String.join(",", c)); }
        for (List<String> g : actual) { List<String> c = new ArrayList<>(g); Collections.sort(c); a.add(String.join(",", c)); }
        Collections.sort(e); Collections.sort(a);
        assertEquals(e, a);
    }
    @Test void example() { same(List.of(List.of("bat"), List.of("nat", "tan"), List.of("ate", "eat", "tea")), new GroupAnagrams().groupAnagrams(new String[] {"eat", "tea", "tan", "ate", "nat", "bat"})); }
    @Test void empty() { same(List.of(List.of("")), new GroupAnagrams().groupAnagrams(new String[] {""})); }
    @Test void sameLettersDifferentCounts() { same(List.of(List.of("ab"), List.of("aab")), new GroupAnagrams().groupAnagrams(new String[] {"ab", "aab"})); }
}
