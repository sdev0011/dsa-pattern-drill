package drill.p14_strings.s1_trie;

import java.util.*;
import drill.common.*;

/*
 * Search Suggestions System  (Medium)
 * Pattern: Trie and string match  >  Trie
 *
 * PROBLEM
 * After each character of searchWord is typed, return up to 3 products that start with the
 * typed prefix, in lexicographic order. One list per typed character.
 *
 * NOTE
 * Products list, then a search word typed one character at a time. After each character,
 * return up to 3 products with that prefix, lexicographic. A trie with a bounded list, or
 * sort the products and lower-bound the prefix.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  products = {"havana"}, searchWord = "tat"
 *     Output: [[], [], []]
 *
 *   Example 2
 *     Input:  products = {"havana"}, searchWord = "hx"
 *     Output: [["havana"], []]
 *
 * CONSTRAINTS
 *   - 1 <= products.length <= 1000
 *   - 1 <= products[i].length <= 3000
 *   - lowercase English letters; products are unique
 *   - 1 <= searchWord.length <= 1000
 *
 * Target: O(total chars + n log n) time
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
public class SearchSuggestionsSystem {
    public List<List<String>> suggestedProducts(String[] products, String searchWord) {
        throw new UnsupportedOperationException("TODO");
    }
}
