package drill.p10_graphs.s1_bfs;

import java.util.*;
import drill.common.*;

/*
 * Word Ladder  (Hard)
 * Pattern: Graphs  >  BFS and flood fill
 *
 * PROBLEM
 * Each step changes one letter and every intermediate word must be in wordList (beginWord
 * need not be). Return the number of words in the shortest sequence from beginWord to
 * endWord, or 0 if impossible.
 *
 * NOTE
 * One letter change per step, each step must be in the word list. Unweighted shortest path.
 * Mark a word when you enqueue it. Building the graph naively is O(N^2 L); bucket words by
 * a blanked pattern.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  beginWord = "hit", endWord = "cog", wordList = ["hot", "dot", "dog", "lot", "log", "cog"]
 *     Output: 5
 *
 *   Example 2
 *     Input:  beginWord = "hit", endWord = "cog", wordList = ["hot", "dot", "dog", "lot", "log"]
 *     Output: 0
 *
 * CONSTRAINTS
 *   - 1 <= beginWord.length <= 10
 *   - endWord and every word in wordList have the same length as beginWord
 *   - 1 <= wordList.size() <= 5000, words are unique
 *   - lowercase English letters
 *   - beginWord != endWord
 *
 * Target: O(N * L^2) time typical
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Moving onto a cell has cost 0 or 1. Plain BFS is wrong. 0-1 BFS (deque) is the
 * replacement, in the shortest-path subpattern.
 *   Which line of your code breaks?
 */
public class WordLadder {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        throw new UnsupportedOperationException("TODO");
    }
}
