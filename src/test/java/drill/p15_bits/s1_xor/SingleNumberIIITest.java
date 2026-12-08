package drill.p15_bits.s1_xor;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class SingleNumberIIITest {
    @Test void example() { Check.sameInts(new int[] {3, 5}, new SingleNumberIII().singleNumber(new int[] {1, 2, 1, 3, 2, 5})); }
    @Test void pair() { Check.sameInts(new int[] {-1, 0}, new SingleNumberIII().singleNumber(new int[] {-1, 0})); }
    @Test void minValue() { Check.sameInts(new int[] {Integer.MIN_VALUE, 0}, new SingleNumberIII().singleNumber(new int[] {Integer.MIN_VALUE, 5, 0, 5})); }
}
