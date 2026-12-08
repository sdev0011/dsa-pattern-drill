package drill.p13_greedy.s1_sortscan;

import java.util.*;
import drill.common.*;

/*
 * Task Scheduler  (Medium)
 * Pattern: Greedy  >  Sort, then one scan
 *
 * Identical tasks need a cooldown n between them. Minimum time, idle slots count. The
 * formula from the max frequency is the answer; a simulation is how you check it.
 *
 * CONTRACT
 * tasks are 'A'..'Z'. Each time unit runs one task or idles. Two runs of the same task need
 * at least n units between them. Return the minimum total time, idle units included.
 *
 * Target: O(n) time after counting
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Items have two competing keys that do not share an order (weight and value with a
 * capacity). Greedy by ratio fails. That is knapsack DP.
 *   Which line of your code breaks?
 */
public class TaskScheduler {
    public int leastInterval(char[] tasks, int n) {
        throw new UnsupportedOperationException("TODO");
    }
}
