package drill.p13_greedy.s1_sortscan;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class TaskSchedulerTest {
    @Test void example() { assertEquals(8, new TaskScheduler().leastInterval("AAABBB".toCharArray(), 2)); }
    @Test void noCooldown() { assertEquals(6, new TaskScheduler().leastInterval("AAABBB".toCharArray(), 0)); }
    @Test void manyIdles() { assertEquals(16, new TaskScheduler().leastInterval("AAAAAABCDEFG".toCharArray(), 2)); }
    @Test void noIdleNeeded() { assertEquals(6, new TaskScheduler().leastInterval("ACABDB".toCharArray(), 1)); }
}
