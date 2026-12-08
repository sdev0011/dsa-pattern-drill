package drill.p13_greedy.s1_sortscan;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class QueueReconstructionByHeightTest {
    @Test void example() { assertArrayEquals(new int[][] {{5, 0}, {7, 0}, {5, 2}, {6, 1}, {4, 4}, {7, 1}}, new QueueReconstructionByHeight().reconstructQueue(new int[][] {{7, 0}, {4, 4}, {7, 1}, {5, 0}, {6, 1}, {5, 2}})); }
    @Test void second() { assertArrayEquals(new int[][] {{4, 0}, {5, 0}, {2, 2}, {3, 2}, {1, 4}, {6, 0}}, new QueueReconstructionByHeight().reconstructQueue(new int[][] {{6, 0}, {5, 0}, {4, 0}, {3, 2}, {2, 2}, {1, 4}})); }
    @Test void single() { assertArrayEquals(new int[][] {{1, 0}}, new QueueReconstructionByHeight().reconstructQueue(new int[][] {{1, 0}})); }
}
