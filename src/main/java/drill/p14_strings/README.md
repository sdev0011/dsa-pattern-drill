# 14. Trie and string match

**When you see this:** Prefixes, a dictionary of words, or substring equality. A fixed alphabet is the tell for a trie. A match of length m inside n is hash or KMP, not a trie.

## The shared shape

```java
// Trie: one node per prefix. A child edge is one character.
// Rolling hash: hash(s[l, r)) = prefix[r] - prefix[l] * base^(r - l), mod a prime.
// KMP: the prefix table says how far the pattern still matches after a failure.
```

## Which subpattern?

**Trie** for many words or prefixes (autocomplete, many words on one board). **Rolling hash / KMP** for finding one pattern in a long text, or comparing substrings. **Whole-string frequency** (count arrays) for anagrams and character counts when nothing slides.

| Subpattern | Reach for it when |
|---|---|
| [Trie](s1_trie/README.md) | Insert words, test a prefix, or run many words against one board. The work should be proportional to the characters you type, not to the dictionary size. |
| [Rolling hash and KMP](s2_hash/README.md) | Find a pattern in a text, the longest duplicated substring, or any equality of two slices. You do not need the dictionary structure. |
| [Whole-string frequency](s3_freq/README.md) | Anagrams of an entire string, the first unique character, or a sort by frequency. The window does not slide. |

## Recognition check

> You will run thousands of dictionary words against one letter board and must list which words appear as paths.

<details><summary>Answer</summary>

One word is plain backtracking. Thousands of words is a trie walked by the same backtracking, so shared prefixes are searched once.

</details>

Work through the subpattern folders in order. Each one has its own README with the template, then four questions.
