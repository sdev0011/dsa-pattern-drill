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
 * WHAT TO IMPLEMENT
 * Modules are numbered 0 to n - 1. Each pair {before, after} means before must finish
 * before after can start.
 *
 * hasCycle(n, prereq) returns true if the pairs contain a cycle.
 * minTime(n, prereq, duration): any number of modules may run at the same time. Return the
 * time until every module is finished, or -1 on a cycle.
 * minTerms(n, prereq, w): each module takes one term, and a term holds at most w modules
 * whose prerequisites finished in earlier terms. Return the minimum number of terms, or -1
 * on a cycle. (For this method n <= 15.)
 *
 * FIX TO THE BRIEF: for minTerms, popping any w ready modules per Kahn round is NOT optimal
 * (which w you pick matters; the general problem is NP-hard). This file limits minTerms to
 * n <= 15, so use a bitmask DP over completed sets (LeetCode 1494 "Parallel Courses II").
 * One test is built to break the greedy.
 *
 * EXAMPLES
 *   Example 1
 *     hasCycle(3, {{0, 2}, {1, 2}})                   -> false
 *     minTime(3, {{0, 2}, {1, 2}}, {1, 1, 100})       -> 101
 *     minTerms(3, {{0, 2}, {1, 2}}, 1)                -> 3
 *     minTerms(5, {{2, 3}, {3, 4}}, 2)                -> 3   (greedy Kahn rounds can give 4)
 *     Explanation: Modules 0 and 1 take 1 unit each and both unlock module 2, which
 *     takes 100. Module 2 can start at time 1, so everything is done at 101, not after
 *     "2 rounds".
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
