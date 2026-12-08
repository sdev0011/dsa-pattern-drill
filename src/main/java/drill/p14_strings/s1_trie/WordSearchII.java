package drill.p14_strings.s1_trie;

import java.util.*;
import drill.common.*;

/*
 * Word Search II  (Hard)
 * Pattern: Trie and string match  >  Trie
 *
 * PROBLEM
 * Given a board of letters and a list of words, return every word that can be traced on the
 * board through adjacent cells (up, down, left, right), using each cell at most once per
 * word. Return each found word once, in any order.
 *
 * The board must look exactly as it did before when the method returns (the tests check).
 *
 * HINT
 * Many words, one board. A trie of the words, then the word-search backtracking walks the
 * trie instead of the word list. This is the bridge between the trie and the prune
 * template. Unmark cells. Avoid duplicate finds.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  board = ["oaan",
 *                       "etae",
 *                       "ihkr",
 *                       "iflv"], words = {"oath", "pea", "eat", "rain"}
 *     Output: [eat, oath]  (any order)
 *     Explanation: "oath" and "eat" can be traced. "pea" and "rain" cannot.
 *
 *   Example 2
 *     Input:  board = ["ab", "cd"], words = {"abcb"}
 *     Output: []
 *
 * CONSTRAINTS
 *   - 1 <= rows, cols <= 12
 *   - 1 <= words.length <= 3 * 10^4
 *   - 1 <= words[i].length <= 10, words are unique
 *   - lowercase English letters
 *
 * Target: Board times branching, pruned by the trie
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * The dictionary is one pattern and the text is huge. A trie of one word is a slow way to
 * write contains. Use the hash or KMP subpattern.
 *   Which line of your code breaks?
 */
public class WordSearchII {
    public List<String> findWords(char[][] board, String[] words) {
        throw new UnsupportedOperationException("TODO");
    }
}
