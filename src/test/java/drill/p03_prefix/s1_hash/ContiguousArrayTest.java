package drill.p03_prefix.s1_hash;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class ContiguousArrayTest {
    @Test void pair() { assertEquals(2, new ContiguousArray().findMaxLength(new int[] {0, 1})); }
    @Test void three() { assertEquals(2, new ContiguousArray().findMaxLength(new int[] {0, 1, 0})); }
    @Test void longer() { assertEquals(6, new ContiguousArray().findMaxLength(new int[] {0, 0, 1, 0, 0, 0, 1, 1})); }
    @Test void none() { assertEquals(0, new ContiguousArray().findMaxLength(new int[] {0, 0})); }
}
