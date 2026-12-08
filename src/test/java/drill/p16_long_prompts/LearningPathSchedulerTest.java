package drill.p16_long_prompts;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class LearningPathSchedulerTest {
    private static final int[][] PROMPT = {{0, 2}, {1, 2}};
    @Test void noCycle() { assertFalse(new LearningPathScheduler().hasCycle(3, PROMPT)); }
    @Test void cycle() { assertTrue(new LearningPathScheduler().hasCycle(2, new int[][] {{0, 1}, {1, 0}})); }
    @Test void promptCounterexample() { assertEquals(101, new LearningPathScheduler().minTime(3, PROMPT, new int[] {1, 1, 100})); }
    @Test void longestWeightedChain() { assertEquals(8, new LearningPathScheduler().minTime(4, new int[][] {{0, 2}, {1, 2}, {2, 3}}, new int[] {3, 2, 4, 1})); }
    @Test void minTimeOnCycle() { assertEquals(-1, new LearningPathScheduler().minTime(2, new int[][] {{0, 1}, {1, 0}}, new int[] {1, 1})); }
    @Test void termsOneAtATime() { assertEquals(3, new LearningPathScheduler().minTerms(3, PROMPT, 1)); }
    @Test void termsTwoAtATime() { assertEquals(2, new LearningPathScheduler().minTerms(3, PROMPT, 2)); }
    @Test void greedyKahnRoundsFail() { assertEquals(3, new LearningPathScheduler().minTerms(5, new int[][] {{2, 3}, {3, 4}}, 2)); }
    @Test void termsOnCycle() { assertEquals(-1, new LearningPathScheduler().minTerms(2, new int[][] {{0, 1}, {1, 0}}, 2)); }
}
