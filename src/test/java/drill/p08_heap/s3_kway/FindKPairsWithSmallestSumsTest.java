package drill.p08_heap.s3_kway;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class FindKPairsWithSmallestSumsTest {
    @Test void example() { Check.sameRows(Check.rows(new int[] {1, 2}, new int[] {1, 4}, new int[] {1, 6}), new FindKPairsWithSmallestSums().kSmallestPairs(new int[] {1, 7, 11}, new int[] {2, 4, 6}, 3)); }
    @Test void duplicates() { Check.sameRows(Check.rows(new int[] {1, 1}, new int[] {1, 1}), new FindKPairsWithSmallestSums().kSmallestPairs(new int[] {1, 1, 2}, new int[] {1, 2, 3}, 2)); }
    @Test void fewerThanK() { Check.sameRows(Check.rows(new int[] {1, 3}, new int[] {2, 3}), new FindKPairsWithSmallestSums().kSmallestPairs(new int[] {1, 2}, new int[] {3}, 3)); }
}
