# 14. Trie and string match

**Signal.** Prefixes, a dictionary of words, or substring equality. A fixed alphabet is the tell for a trie. A match of length m inside n is hash or KMP, not a trie.

```java
// Trie: one node per prefix. A child edge is one character.
// Rolling hash: hash(s[l, r)) = prefix[r] - prefix[l] * base^(r - l), mod a prime.
// KMP: the prefix table says how far the pattern still matches after a failure.
```

## 14.1 Trie

- **Signal:** Insert words, test a prefix, or run many words against one board. The work should be proportional to the characters you type, not to the dictionary size.
- **Invariant:** A node is a prefix. end marks a word that stops here. A top-k list stored on the node is the best answers in that subtree, kept sorted and truncated on the way down the insert.
- **Pitfall:** Assuming 26 lowercase letters when the input has digits or uppercase. Size the array to the actual alphabet or use a map. For Word Search II, unmark the board cell, and remove a word from the trie after you find it or you will emit it twice.
- **Mutation:** The dictionary is one pattern and the text is huge. A trie of one word is a slow way to write contains. Use the hash or KMP subpattern.

```java
class Node {
    Node[] ch = new Node[26];
    boolean end;
}
Node root = new Node();
void insert(String w) {
    Node n = root;
    for (int i = 0; i < w.length(); i++) {
        int c = w.charAt(i) - 'a';
        if (n.ch[c] == null) n.ch[c] = new Node();
        n = n.ch[c];
    }
    n.end = true;
}
boolean startsWith(String p) {
    Node n = root;
    for (int i = 0; i < p.length(); i++) {
        n = n.ch[p.charAt(i) - 'a'];
        if (n == null) return false;
    }
    return true;
}
// Typeahead top-k: each node keeps a list of at most k words in its subtree.
// On insert, update that list at every node you walk. Query is then O(prefix + k).
```

Trace: `insert car, cat`

| move | state |
|---|---|
| insert car | root·c·a·r(end) |
| insert cat | shares c·a, adds t(end) |
| startsWith ca | true (path exists) |
| search ca | false (a has no end flag) |

Drills:

- [Implement Trie](../../src/main/java/drill/p14_strings/s1_trie/ImplementTrie.java) (Medium): O(length) per call
- [Search Suggestions System](../../src/main/java/drill/p14_strings/s1_trie/SearchSuggestionsSystem.java) (Medium): O(total chars + n log n) time
- [Replace Words](../../src/main/java/drill/p14_strings/s1_trie/ReplaceWords.java) (Medium): O(total chars) time
- [Word Search II](../../src/main/java/drill/p14_strings/s1_trie/WordSearchII.java) (Hard): Board times branching, pruned by the trie

## 14.2 Rolling hash and KMP

- **Signal:** Find a pattern in a text, the longest duplicated substring, or any equality of two slices. You do not need the dictionary structure.
- **Invariant:** A single mod can collide. For a yes/no match, confirm the slice when the hash hits, or use two mods. The interview accepts one mod if you mention the collision.
- **Pitfall:** Java % of a negative number is negative. Normalize after every subtraction. Also h[l] * base^(r-l) must be reduced; with MOD = 1e9+7 the product of two reduced values still fits in a signed 64-bit long.
- **Mutation:** The pattern has wildcards. A plain hash equality fails. KMP also fails. Say so; the fallback is a scan, or a hash per wildcard class if the wildcard set is tiny.

```java
static final long MOD = 1_000_000_007L;
static final long BASE = 911382323L;
long[] h, pow;
void build(String s) {
    int n = s.length();
    h = new long[n + 1];
    pow = new long[n + 1];
    pow[0] = 1;
    for (int i = 0; i < n; i++) {
        h[i + 1] = (h[i] * BASE + s.charAt(i)) % MOD;
        pow[i + 1] = pow[i] * BASE % MOD;
    }
}
long slice(int l, int r) { // [l, r)
    long v = (h[r] - h[l] * pow[r - l]) % MOD;
    return v < 0 ? v + MOD : v;
}

// KMP prefix table. pi[i] is the longest proper prefix that is a suffix of p[0..i].
int[] lps(String p) {
    int[] pi = new int[p.length()];
    for (int i = 1, len = 0; i < p.length(); ) {
        if (p.charAt(i) == p.charAt(len)) pi[i++] = ++len;
        else if (len > 0) len = pi[len - 1];
        else i++;
    }
    return pi;
}
```

Trace: `pi of "aabaaab"`

| move | state |
|---|---|
| i=1..3 | pi = [0, 1, 0, 1]  (mismatch at b falls back to 0) |
| i=4 | a matches p[1] → 2 |
| i=5 | a ≠ p[2]=b → len = pi[1] = 1 → a matches → 2 |
| i=6 | b matches p[2] → 3 · pi = [0,1,0,1,2,2,3] |

Drills:

- [Find the Index of the First Occurrence](../../src/main/java/drill/p14_strings/s2_hash/FirstOccurrence.java) (Easy): O(n + m) time
- [Repeated DNA Sequences](../../src/main/java/drill/p14_strings/s2_hash/RepeatedDNASequences.java) (Medium): O(n) time
- [Longest Duplicate Substring](../../src/main/java/drill/p14_strings/s2_hash/LongestDuplicateSubstring.java) (Hard): O(n log n) hashes
- [Longest Happy Prefix](../../src/main/java/drill/p14_strings/s2_hash/LongestHappyPrefix.java) (Hard): O(n) time

## 14.3 Whole-string frequency

- **Signal:** Anagrams of an entire string, the first unique character, or a sort by frequency. The window does not slide.
- **Invariant:** Two strings are anagrams iff their 26-length count arrays are equal, or their sorted forms are equal. Sorting is O(n log n) per string; counts are linear in the alphabet.
- **Pitfall:** Using this for a substring anagram inside a longer text. That is a fixed window. If you recount from scratch at every index you will time out.
- **Mutation:** The alphabet is Unicode. A length-26 array is wrong. Use a map, and say the cost.

```java
boolean anagram(String s, String t) {
    if (s.length() != t.length()) return false;
    int[] cnt = new int[26];
    for (int i = 0; i < s.length(); i++) {
        cnt[s.charAt(i) - 'a']++;
        cnt[t.charAt(i) - 'a']--;
    }
    for (int c : cnt) if (c != 0) return false;
    return true;
}
// Group anagrams: the map key is the count array wrapped as a string
// (26 counts separated by a comma) or the sorted string.
// First unique: one count pass, second pass in original order, return the first index with count 1.
```

Trace: `s = rat, t = tar`

| move | state |
|---|---|
| i=0 | r +1, t −1 |
| i=1 | a +1, a −1 |
| i=2 | t +1, r −1 → every count 0 → anagram |

Drills:

- [Valid Anagram](../../src/main/java/drill/p14_strings/s3_freq/ValidAnagram.java) (Easy): O(n) time
- [Group Anagrams](../../src/main/java/drill/p14_strings/s3_freq/GroupAnagrams.java) (Medium): O(total chars) with counts
- [First Unique Character](../../src/main/java/drill/p14_strings/s3_freq/FirstUniqueCharacter.java) (Easy): O(n) time
- [Sort Characters By Frequency](../../src/main/java/drill/p14_strings/s3_freq/SortCharactersByFrequency.java) (Medium): O(n) time with buckets
