package drill.p16_long_prompts;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class PickerKeysAndConveyorsTest {
    @Test void keyBehindStart() { assertEquals(6, new PickerKeysAndConveyors().minTimeWithKeys(new String[] {"S.A.P", "a####"})); }
    @Test void noKey() { assertEquals(-1, new PickerKeysAndConveyors().minTimeWithKeys(new String[] {"SAP"})); }
    @Test void noDoors() { assertEquals(3, new PickerKeysAndConveyors().minTimeWithKeys(new String[] {"S..P"})); }
    @Test void maskMattersNotJustCell() { assertEquals(10, new PickerKeysAndConveyors().minTimeWithKeys(new String[] {"..a", "S##", ".#.", "A.P"})); }
    @Test void conveyorsAreFree() { assertEquals(1, new PickerKeysAndConveyors().minTimeWithConveyors(new String[] {"S>>>P"})); }
    @Test void plainWalk() { assertEquals(3, new PickerKeysAndConveyors().minTimeWithConveyors(new String[] {"S..P"})); }
    @Test void againstTheBelt() { assertEquals(4, new PickerKeysAndConveyors().minTimeWithConveyors(new String[] {"S<<<P"})); }
    @Test void blocked() { assertEquals(-1, new PickerKeysAndConveyors().minTimeWithConveyors(new String[] {"S#P"})); }
    @Test void downBelt() { assertEquals(1, new PickerKeysAndConveyors().minTimeWithConveyors(new String[] {"Sv", ".v", ".P"})); }
}
