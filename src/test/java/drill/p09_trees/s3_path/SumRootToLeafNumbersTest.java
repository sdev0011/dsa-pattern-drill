package drill.p09_trees.s3_path;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class SumRootToLeafNumbersTest {
    @Test void example() { assertEquals(25, new SumRootToLeafNumbers().sumNumbers(TreeNode.of(1, 2, 3))); }
    @Test void second() { assertEquals(1026, new SumRootToLeafNumbers().sumNumbers(TreeNode.of(4, 9, 0, 5, 1))); }
    @Test void zero() { assertEquals(0, new SumRootToLeafNumbers().sumNumbers(TreeNode.of(0))); }
    @Test void oneSided() { assertEquals(123, new SumRootToLeafNumbers().sumNumbers(TreeNode.of(1, null, 2, null, 3))); }
}
