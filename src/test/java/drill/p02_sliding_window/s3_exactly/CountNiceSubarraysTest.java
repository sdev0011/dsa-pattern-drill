package drill.p02_sliding_window.s3_exactly;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class CountNiceSubarraysTest {
    @Test void example() { assertEquals(2, new CountNiceSubarrays().numberOfSubarrays(new int[] {1, 1, 2, 1, 1}, 3)); }
    @Test void noOdds() { assertEquals(0, new CountNiceSubarrays().numberOfSubarrays(new int[] {2, 4, 6}, 1)); }
    @Test void paddedWithEvens() { assertEquals(16, new CountNiceSubarrays().numberOfSubarrays(new int[] {2, 2, 2, 1, 2, 2, 1, 2, 2, 2}, 2)); }
    @Test void single() { assertEquals(1, new CountNiceSubarrays().numberOfSubarrays(new int[] {3}, 1)); }
}
