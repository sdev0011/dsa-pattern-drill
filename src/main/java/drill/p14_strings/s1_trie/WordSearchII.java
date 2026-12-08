package drill.p14_strings.s1_trie;

import java.util.*;
import drill.common.*;

/*
 * Word Search II  (Hard)
 * Pattern: Trie and string match  >  Trie
 *
 * Many words, one board. A trie of the words, then the word-search backtracking walks the
 * trie instead of the word list. This is the bridge between the trie and the prune
 * template. Unmark cells. Avoid duplicate finds.
 *
 * CONTRACT
 * Return every word from words that can be traced on the board (adjacent cells, 4
 * directions, no cell reused within a word). Each found word once, any order. Restore the
 * board afterwards (the tests check).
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
