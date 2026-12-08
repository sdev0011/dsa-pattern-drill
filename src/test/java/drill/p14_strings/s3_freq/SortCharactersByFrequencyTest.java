package drill.p14_strings.s3_freq;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class SortCharactersByFrequencyTest {
    private static void check(String s) {
        String got = new SortCharactersByFrequency().frequencySort(s);
        char[] a = s.toCharArray(), b = got.toCharArray(); Arrays.sort(a); Arrays.sort(b);
        assertArrayEquals(a, b, "must use exactly the same characters");
        Map<Character, Integer> cnt = new HashMap<>();
        for (char c : s.toCharArray()) cnt.merge(c, 1, Integer::sum);
        int i = 0, prev = Integer.MAX_VALUE;
        while (i < got.length()) {
            char c = got.charAt(i); int f = cnt.get(c);
            assertTrue(f <= prev, "frequencies must not increase");
            for (int j = 0; j < f; j++) assertEquals(c, got.charAt(i + j), "copies of " + c + " must be together");
            i += f; prev = f;
        }
    }
    @Test void tree() { check("tree"); }
    @Test void tie() { check("cccaaa"); }
    @Test void caseMatters() { check("Aabb"); }
    @Test void single() { check("z"); }
}
