package drill.p09_trees.s2_bfs;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class MinimumDepthTest {
    @Test void example() { assertEquals(2, new MinimumDepth().minDepth(TreeNode.of(3, 9, 20, null, null, 15, 7))); }
    @Test void oneChildIsNotALeaf() { assertEquals(5, new MinimumDepth().minDepth(TreeNode.of(2, null, 3, null, 4, null, 5, null, 6))); }
    @Test void empty() { assertEquals(0, new MinimumDepth().minDepth(null)); }
    @Test void rootWithOneChild() { assertEquals(2, new MinimumDepth().minDepth(TreeNode.of(1, 2))); }
}
