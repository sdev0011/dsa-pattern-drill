package drill.p09_trees.s3_path;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class PathSumTest {
    @Test void example() { assertTrue(new PathSum().hasPathSum(TreeNode.of(5, 4, 8, 11, null, 13, 4, 7, 2, null, null, null, 1), 22)); }
    @Test void none() { assertFalse(new PathSum().hasPathSum(TreeNode.of(1, 2, 3), 5)); }
    @Test void empty() { assertFalse(new PathSum().hasPathSum(null, 0)); }
    @Test void rootIsNotALeaf() { assertFalse(new PathSum().hasPathSum(TreeNode.of(1, 2), 1)); }
}
