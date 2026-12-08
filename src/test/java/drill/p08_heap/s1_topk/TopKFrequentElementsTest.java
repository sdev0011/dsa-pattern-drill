package drill.p08_heap.s1_topk;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class TopKFrequentElementsTest {
    @Test void example() { Check.sameInts(new int[] {1, 2}, new TopKFrequentElements().topKFrequent(new int[] {1, 1, 1, 2, 2, 3}, 2)); }
    @Test void single() { Check.sameInts(new int[] {1}, new TopKFrequentElements().topKFrequent(new int[] {1}, 1)); }
    @Test void middleWins() { Check.sameInts(new int[] {5}, new TopKFrequentElements().topKFrequent(new int[] {4, 4, 5, 5, 5, 6}, 1)); }
    @Test void negatives() { Check.sameInts(new int[] {-1, 2}, new TopKFrequentElements().topKFrequent(new int[] {-1, -1, 2, 2, 3}, 2)); }
}
