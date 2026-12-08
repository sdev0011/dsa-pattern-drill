package drill.p09_trees.s1_dfs;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class LowestCommonAncestorTest {
    private static final TreeNode T = TreeNode.of(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);
    @Test void acrossRoot() { assertSame(T, new LowestCommonAncestor().lowestCommonAncestor(T, TreeNode.find(T, 5), TreeNode.find(T, 1))); }
    @Test void ancestorOfItself() { assertSame(TreeNode.find(T, 5), new LowestCommonAncestor().lowestCommonAncestor(T, TreeNode.find(T, 5), TreeNode.find(T, 4))); }
    @Test void deep() { assertSame(TreeNode.find(T, 2), new LowestCommonAncestor().lowestCommonAncestor(T, TreeNode.find(T, 7), TreeNode.find(T, 4))); }
    @Test void two() { TreeNode t = TreeNode.of(1, 2); assertSame(t, new LowestCommonAncestor().lowestCommonAncestor(t, t, t.left)); }
}
