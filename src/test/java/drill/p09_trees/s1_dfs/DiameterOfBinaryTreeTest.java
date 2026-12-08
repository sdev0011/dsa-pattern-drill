package drill.p09_trees.s1_dfs;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class DiameterOfBinaryTreeTest {
    @Test void example() { assertEquals(3, new DiameterOfBinaryTree().diameterOfBinaryTree(TreeNode.of(1, 2, 3, 4, 5))); }
    @Test void two() { assertEquals(1, new DiameterOfBinaryTree().diameterOfBinaryTree(TreeNode.of(1, 2))); }
    @Test void single() { assertEquals(0, new DiameterOfBinaryTree().diameterOfBinaryTree(TreeNode.of(1))); }
    @Test void notThroughRoot() { assertEquals(4, new DiameterOfBinaryTree().diameterOfBinaryTree(TreeNode.of(1, 2, null, 3, 4, 5, null, null, 6))); }
}
