package drill.p16_long_prompts;

import java.util.*;
import drill.common.*;

/*
 * Learning-path scheduler  (Google-style, Hard)
 * Long prompt: more than one pattern hides in this paragraph.
 *
 * A learning path has n modules, n up to 100,000, and prerequisite pairs (before, after)
 * meaning before must be completed before after can start. Each module has a positive
 * duration. Answer three questions, and do not use one of them as the answer to another.
 * First: is there a cycle, in which case the path is impossible? Second: if any number of
 * modules may run at the same time, as soon as their prerequisites are done, what is the
 * minimum time until every module is done? Durations matter here. Third: ignore durations
 * and treat each module as occupying one term. A term may run at most W modules, and only
 * modules whose prerequisites are already finished. What is the minimum number of terms? W
 * is at least 1. If you answer the second question with the number of Kahn rounds, give the
 * counterexample that breaks that, using two modules of duration 1 that both unlock a
 * module of duration 100.
 *
 * CONTRACT FOR THIS FILE
 * Modules 0..n-1. prereq[i] = {before, after}: before must finish before after starts (the
 * prompt's order).
 * hasCycle: true if the prerequisites contain a cycle.
 * minTime: unlimited parallelism, module i takes duration[i]; the time until every module
 * is done; -1 on a cycle.
 * minTerms: every module takes one term, at most w modules per term, only modules whose
 * prerequisites finished in earlier terms; the minimum number of terms; -1 on a cycle.
 * FIX TO THE BRIEF: for minTerms, popping any w ready modules per Kahn round is NOT optimal
 * (which w you pick matters; the general problem is NP-hard). This file limits minTerms to
 * n <= 15, so use a bitmask DP over completed sets (LeetCode 1494 "Parallel Courses II").
 * One test is built to break the greedy.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  n = 3, prereq = PROMPT
 *     Output: false
 *
 *   Example 2
 *     Input:  n = 2, prereq = {{0, 1}, {1, 0}}
 *     Output: true
 *
 * CONSTRAINTS
 *   - 1 <= n <= 10^5 for hasCycle and minTime
 *   - 1 <= n <= 15 for minTerms
 *   - 1 <= duration[i] <= 10^4
 *   - 1 <= w <= n
 *
 * BEFORE YOU TYPE
 * Questions this paragraph asks (one line each, mapped to a subpattern):
 *   1.
 *   2.
 *   3.
 * Solve order:
 * Complexity:
 */
public class LearningPathScheduler {
    public boolean hasCycle(int n, int[][] prereq) {
        throw new UnsupportedOperationException("TODO");
    }
    public long minTime(int n, int[][] prereq, int[] duration) {
        throw new UnsupportedOperationException("TODO");
    }
    public int minTerms(int n, int[][] prereq, int w) {
        throw new UnsupportedOperationException("TODO");
    }
}
