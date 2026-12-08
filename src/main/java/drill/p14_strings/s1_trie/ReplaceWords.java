package drill.p14_strings.s1_trie;

import java.util.*;
import drill.common.*;

/*
 * Replace Words  (Medium)
 * Pattern: Trie and string match  >  Trie
 *
 * PROBLEM
 * Replace each word of sentence with the shortest dictionary root that is a prefix of it
 * (if any). Words are separated by single spaces.
 *
 * NOTE
 * A dictionary of roots. Replace each word in the sentence by the shortest root that is a
 * prefix of it. The trie walk stops at the first end flag if you inserted all roots and you
 * always prefer the shortest; check that your walk does that and not a longer root.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  dictionary = ["cat", "bat", "rat"], sentence = "the cattle was rattled by the battery"
 *     Output: "the cat was rat by the bat"
 *
 *   Example 2
 *     Input:  dictionary = ["a", "b", "c"], sentence = "aadsfasf absbs bbab cadsfafs"
 *     Output: "a a b c"
 *
 * CONSTRAINTS
 *   - 1 <= dictionary.size() <= 1000
 *   - 1 <= root length <= 100
 *   - 1 <= sentence.length <= 10^6
 *   - lowercase letters; words separated by single spaces, no leading or trailing space
 *
 * Target: O(total chars) time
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
public class ReplaceWords {
    public String replaceWords(List<String> dictionary, String sentence) {
        throw new UnsupportedOperationException("TODO");
    }
}
