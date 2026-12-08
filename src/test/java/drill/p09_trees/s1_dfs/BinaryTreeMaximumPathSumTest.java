package drill.p09_trees.s1_dfs;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class BinaryTreeMaximumPathSumTest {
    @Test void small() { assertEquals(6, new BinaryTreeMaximumPathSum().maxPathSum(TreeNode.of(1, 2, 3))); }
    @Test void example() { assertEquals(42, new BinaryTreeMaximumPathSum().maxPathSum(TreeNode.of(-10, 9, 20, null, null, 15, 7))); }
    @Test void singleNegative() { assertEquals(-3, new BinaryTreeMaximumPathSum().maxPathSum(TreeNode.of(-3))); }
    @Test void dropNegativeChild() { assertEquals(2, new BinaryTreeMaximumPathSum().maxPathSum(TreeNode.of(2, -1))); }
    @Test void allNegative() { assertEquals(-1, new BinaryTreeMaximumPathSum().maxPathSum(TreeNode.of(-2, -1))); }
}
