package drill.p15_bits.s2_mask;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class CanIWinTest {
    @Test void example() { assertFalse(new CanIWin().canIWin(10, 11)); }
    @Test void zeroTarget() { assertTrue(new CanIWin().canIWin(10, 0)); }
    @Test void oneTarget() { assertTrue(new CanIWin().canIWin(10, 1)); }
    @Test void small() { assertTrue(new CanIWin().canIWin(4, 6)); }
    @Test void poolTooSmall() { assertFalse(new CanIWin().canIWin(5, 50)); }
    @Test void exactPoolEvenCount() { assertFalse(new CanIWin().canIWin(20, 210)); }
}
