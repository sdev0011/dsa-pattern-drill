package drill.p13_greedy.s1_sortscan;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class AssignCookiesTest {
    @Test void example() { assertEquals(1, new AssignCookies().findContentChildren(new int[] {1, 2, 3}, new int[] {1, 1})); }
    @Test void all() { assertEquals(2, new AssignCookies().findContentChildren(new int[] {1, 2}, new int[] {1, 2, 3})); }
    @Test void unsorted() { assertEquals(2, new AssignCookies().findContentChildren(new int[] {10, 9, 8, 7}, new int[] {5, 6, 7, 8})); }
    @Test void noChildren() { assertEquals(0, new AssignCookies().findContentChildren(new int[] {}, new int[] {1})); }
}
