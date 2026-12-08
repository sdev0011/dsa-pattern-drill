package drill.p09_trees.s3_path;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class PseudoPalindromicPathsTest {
    @Test void example() { assertEquals(2, new PseudoPalindromicPaths().pseudoPalindromicPaths(TreeNode.of(2, 3, 1, 3, 1, null, 1))); }
    @Test void second() { assertEquals(1, new PseudoPalindromicPaths().pseudoPalindromicPaths(TreeNode.of(2, 1, 1, 1, 3, null, null, null, null, null, 1))); }
    @Test void single() { assertEquals(1, new PseudoPalindromicPaths().pseudoPalindromicPaths(TreeNode.of(9))); }
    @Test void none() { assertEquals(0, new PseudoPalindromicPaths().pseudoPalindromicPaths(TreeNode.of(1, 2, 3))); }
}
