package drill.p13_greedy.s3_exchange;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class PartitionLabelsTest {
    @Test void example() { assertEquals(List.of(9, 7, 8), new PartitionLabels().partitionLabels("ababcbacadefegdehijhklij")); }
    @Test void onePart() { assertEquals(List.of(10), new PartitionLabels().partitionLabels("eccbbbbdec")); }
    @Test void allDistinct() { assertEquals(List.of(1, 1, 1), new PartitionLabels().partitionLabels("abc")); }
}
