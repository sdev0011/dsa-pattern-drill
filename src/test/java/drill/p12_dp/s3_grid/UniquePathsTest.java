package drill.p12_dp.s3_grid;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class UniquePathsTest {
    @Test void example() { assertEquals(28, new UniquePaths().uniquePaths(3, 7)); }
    @Test void small() { assertEquals(3, new UniquePaths().uniquePaths(3, 2)); }
    @Test void single() { assertEquals(1, new UniquePaths().uniquePaths(1, 1)); }
    @Test void square() { assertEquals(48620, new UniquePaths().uniquePaths(10, 10)); }
}
