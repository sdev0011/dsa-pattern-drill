# Trie and string match > Trie

> **Signal:** Insert words, test a prefix, or run many words against one board. The work should be proportional to the characters you type, not to the dictionary size.  
> **Invariant (say this before you code):** A node is a prefix. end marks a word that stops here. A top-k list stored on the node is the best answers in that subtree, kept sorted and truncated on the way down the insert.

## The idea

A trie is a tree where each edge is one character, so each node stands for a **prefix**. Inserting a word walks down character by character, creating nodes as needed, and marks the last node `end = true`. Looking up a word or prefix takes as many steps as it has characters, no matter how many words are stored. Many words that share prefixes share nodes.

## When to use it

- Prefix search, autocomplete (keep the top few results on each node), replace words by their shortest root.
- Searching many words on one board (Word Search II): walk the trie and the board together.

## Step by step

1. `class Node { Node[] ch = new Node[26]; boolean end; }`
2. insert: for each char, create the child if missing and move down; at the end, `end = true`.
3. search: walk down; fail on a missing child; at the end, return `node.end`.
4. startsWith: walk down; return true if the walk did not fail.

## Loop condition and pointer moves

- `search` checks the end flag, `startsWith` does not. That is the only difference.
- Shortest root: stop at the **first** node with end = true while walking the word.

## Java template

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

## Worked trace

Input: `insert car, cat`

| Move | State after the move |
|---|---|
| insert car | root·c·a·r(end) |
| insert cat | shares c·a, adds t(end) |
| startsWith ca | true (path exists) |
| search ca | false (a has no end flag) |

## Common mistakes

- Assuming 26 lowercase letters when the input can contain other characters.
- Word Search II: emitting the same word twice (clear `node.word` after finding it), or not restoring the board.
- Assuming 26 lowercase letters when the input has digits or uppercase. Size the array to the actual alphabet or use a map. For Word Search II, unmark the board cell, and remove a word from the trie after you find it or you will emit it twice.

## Complexity

O(length) per operation, O(total characters) memory.

## Mutation to practise after the questions

The dictionary is one pattern and the text is huge. A trie of one word is a slow way to write contains. Use the hash or KMP subpattern.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Implement Trie](ImplementTrie.java) | Medium | insert, search, startsWith. search requires the end flag. startsWith does not. Lowercase English. | O(length) per call |
| 2 | [Search Suggestions System](SearchSuggestionsSystem.java) | Medium | Products list, then a search word typed one character at a time. After each character, return up to 3 products with that prefix, lexicographic. A trie with a bounded list, or sort the products and lower-bound the prefix. | O(total chars + n log n) time |
| 3 | [Replace Words](ReplaceWords.java) | Medium | A dictionary of roots. Replace each word in the sentence by the shortest root that is a prefix of it. The trie walk stops at the first end flag if you inserted all roots and you always prefer the shortest; check that your walk does that and not a longer root. | O(total chars) time |
| 4 | [Word Search II](WordSearchII.java) | Hard | Many words, one board. A trie of the words, then the word-search backtracking walks the trie instead of the word list. This is the bridge between the trie and the prune template. Unmark cells. Avoid duplicate finds. | Board times branching, pruned by the trie |
