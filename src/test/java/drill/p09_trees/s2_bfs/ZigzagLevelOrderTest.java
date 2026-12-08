package drill.p09_trees.s2_bfs;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class ZigzagLevelOrderTest {
    @Test void example() { assertEquals(List.of(List.of(3), List.of(20, 9), List.of(15, 7)), new ZigzagLevelOrder().zigzagLevelOrder(TreeNode.of(3, 9, 20, null, null, 15, 7))); }
    @Test void three() { assertEquals(List.of(List.of(1), List.of(3, 2), List.of(4, 5)), new ZigzagLevelOrder().zigzagLevelOrder(TreeNode.of(1, 2, 3, 4, null, null, 5))); }
    @Test void empty() { assertEquals(List.of(), new ZigzagLevelOrder().zigzagLevelOrder(null)); }
}
