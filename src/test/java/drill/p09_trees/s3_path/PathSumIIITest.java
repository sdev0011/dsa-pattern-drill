package drill.p09_trees.s3_path;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class PathSumIIITest {
    @Test void example() { assertEquals(3, new PathSumIII().pathSum(TreeNode.of(10, 5, -3, 3, 2, null, 11, 3, -2, null, 1), 8)); }
    @Test void second() { assertEquals(3, new PathSumIII().pathSum(TreeNode.of(5, 4, 8, 11, null, 13, 4, 7, 2, null, null, 5, 1), 22)); }
    @Test void overflowIsNotAMatch() { assertEquals(0, new PathSumIII().pathSum(TreeNode.of(1000000000, 1000000000, null, 294967296, null, 1000000000, null, 1000000000, null, 1000000000), 0)); }
    @Test void siblingsDoNotShare() { assertEquals(2, new PathSumIII().pathSum(TreeNode.of(1, 2, 2), 3)); }
}
