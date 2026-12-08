package drill.p12_dp.s2_seq;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class EditDistanceTest {
    @Test void example() { assertEquals(3, new EditDistance().minDistance("horse", "ros")); }
    @Test void second() { assertEquals(5, new EditDistance().minDistance("intention", "execution")); }
    @Test void fromEmpty() { assertEquals(3, new EditDistance().minDistance("", "abc")); }
    @Test void same() { assertEquals(0, new EditDistance().minDistance("abc", "abc")); }
}
