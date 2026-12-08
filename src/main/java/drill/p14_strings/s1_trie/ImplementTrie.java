package drill.p14_strings.s1_trie;

import java.util.*;
import drill.common.*;

/*
 * Implement Trie  (Medium)
 * Pattern: Trie and string match  >  Trie
 *
 * PROBLEM
 * Implement a trie (prefix tree) for lowercase words.
 *
 * insert(word) adds a word. search(word) returns true only if exactly that word was
 * inserted. startsWith(prefix) returns true if any inserted word begins with prefix.
 *
 * HINT
 * insert, search, startsWith. search requires the end flag. startsWith does not. Lowercase
 * English.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     insert("apple")
 *     search("apple")   -> true
 *     search("app")     -> false
 *     startsWith("app") -> true
 *     insert("app")
 *     search("app")     -> true
 *     Explanation: "app" is a prefix of "apple" but was not inserted as a word, until
 *     the second insert.
 *
 * CONSTRAINTS
 *   - 1 <= word.length, prefix.length <= 2000
 *   - lowercase English letters
 *   - at most 3 * 10^4 calls in total
 *
 * Target: O(length) per call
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
public class ImplementTrie {
    public void insert(String word) {
        throw new UnsupportedOperationException("TODO");
    }
    public boolean search(String word) {
        throw new UnsupportedOperationException("TODO");
    }
    public boolean startsWith(String prefix) {
        throw new UnsupportedOperationException("TODO");
    }
}
