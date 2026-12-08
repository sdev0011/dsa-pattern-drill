package drill.p04_binary_search.s1_bound;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class SearchA2DMatrixTest {
    @Test void found() { assertTrue(new SearchA2DMatrix().searchMatrix(new int[][] {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}}, 3)); }
    @Test void missing() { assertFalse(new SearchA2DMatrix().searchMatrix(new int[][] {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}}, 13)); }
    @Test void lastCell() { assertTrue(new SearchA2DMatrix().searchMatrix(new int[][] {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}}, 60)); }
    @Test void beyond() { assertFalse(new SearchA2DMatrix().searchMatrix(new int[][] {{1}}, 2)); }
}
