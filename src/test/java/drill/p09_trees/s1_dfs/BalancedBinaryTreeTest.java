package drill.p09_trees.s1_dfs;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class BalancedBinaryTreeTest {
    @Test void balanced() { assertTrue(new BalancedBinaryTree().isBalanced(TreeNode.of(3, 9, 20, null, null, 15, 7))); }
    @Test void leftHeavy() { assertFalse(new BalancedBinaryTree().isBalanced(TreeNode.of(1, 2, 2, 3, 3, null, null, 4, 4))); }
    @Test void empty() { assertTrue(new BalancedBinaryTree().isBalanced(null)); }
    @Test void rootLooksFineButChildIsNot() { assertFalse(new BalancedBinaryTree().isBalanced(TreeNode.of(1, 2, 2, 3, null, null, 3, 4, null, null, 4))); }
}
