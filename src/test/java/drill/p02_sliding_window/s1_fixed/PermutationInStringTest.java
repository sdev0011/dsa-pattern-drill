package drill.p02_sliding_window.s1_fixed;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class PermutationInStringTest {
    @Test void found() { assertTrue(new PermutationInString().checkInclusion("ab", "eidbaooo")); }
    @Test void notAdjacent() { assertFalse(new PermutationInString().checkInclusion("ab", "eidboaoo")); }
    @Test void atEnd() { assertTrue(new PermutationInString().checkInclusion("adc", "dcda")); }
    @Test void patternLonger() { assertFalse(new PermutationInString().checkInclusion("abc", "ab")); }
}
