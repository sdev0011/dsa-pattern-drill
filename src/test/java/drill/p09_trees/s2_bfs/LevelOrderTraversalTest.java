package drill.p09_trees.s2_bfs;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class LevelOrderTraversalTest {
    @Test void example() { assertEquals(List.of(List.of(3), List.of(9, 20), List.of(15, 7)), new LevelOrderTraversal().levelOrder(TreeNode.of(3, 9, 20, null, null, 15, 7))); }
    @Test void single() { assertEquals(List.of(List.of(1)), new LevelOrderTraversal().levelOrder(TreeNode.of(1))); }
    @Test void empty() { assertEquals(List.of(), new LevelOrderTraversal().levelOrder(null)); }
}
