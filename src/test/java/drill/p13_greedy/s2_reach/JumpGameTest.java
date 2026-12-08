package drill.p13_greedy.s2_reach;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class JumpGameTest {
    @Test void yes() { assertTrue(new JumpGame().canJump(new int[] {2, 3, 1, 1, 4})); }
    @Test void stuckOnZero() { assertFalse(new JumpGame().canJump(new int[] {3, 2, 1, 0, 4})); }
    @Test void single() { assertTrue(new JumpGame().canJump(new int[] {0})); }
    @Test void zerosAtEnd() { assertTrue(new JumpGame().canJump(new int[] {2, 0, 0})); }
}
