package drill.p09_trees.s2_bfs;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class RightSideViewTest {
    @Test void example() { assertEquals(List.of(1, 3, 4), new RightSideView().rightSideView(TreeNode.of(1, 2, 3, null, 5, null, 4))); }
    @Test void rightOnly() { assertEquals(List.of(1, 3), new RightSideView().rightSideView(TreeNode.of(1, null, 3))); }
    @Test void empty() { assertEquals(List.of(), new RightSideView().rightSideView(null)); }
    @Test void leftDeeper() { assertEquals(List.of(1, 3, 4), new RightSideView().rightSideView(TreeNode.of(1, 2, 3, 4))); }
}
