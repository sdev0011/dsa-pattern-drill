package drill.p02_sliding_window.s3_exactly;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class SubarraysWithKDistinctTest {
    @Test void example() { assertEquals(7, new SubarraysWithKDistinct().subarraysWithKDistinct(new int[] {1, 2, 1, 2, 3}, 2)); }
    @Test void three() { assertEquals(3, new SubarraysWithKDistinct().subarraysWithKDistinct(new int[] {1, 2, 1, 3, 4}, 3)); }
    @Test void allSame() { assertEquals(6, new SubarraysWithKDistinct().subarraysWithKDistinct(new int[] {1, 1, 1}, 1)); }
    @Test void tooMany() { assertEquals(0, new SubarraysWithKDistinct().subarraysWithKDistinct(new int[] {1, 2}, 3)); }
}
