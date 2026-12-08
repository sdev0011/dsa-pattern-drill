# Trie and string match > Whole-string frequency

> **Signal:** Anagrams of an entire string, the first unique character, or a sort by frequency. The window does not slide.  
> **Invariant (say this before you code):** Two strings are anagrams iff their 26-length count arrays are equal, or their sorted forms are equal. Sorting is O(n log n) per string; counts are linear in the alphabet.

## The idea

Two strings are anagrams exactly when they contain the same letters the same number of times. Count with an `int[26]` (or a HashMap for larger alphabets): add 1 for each letter of s and subtract 1 for each letter of t, then check that every count is 0. To group anagrams, use the count array (or the sorted string) as a map key.

## When to use it

- Valid anagram, group anagrams, first unique character, sort characters by frequency.
- The whole string is compared, nothing slides (if it slides, use a fixed window).

## Step by step

1. `int[] cnt = new int[26]`.
2. One pass to count.
3. A second pass to answer (the first index with count 1; or build output by frequency using buckets).

## Loop condition and pointer moves

- First unique character needs two passes: during a single left-to-right pass you cannot know yet whether a character repeats later.
- Sorting by frequency: bucket[f] = the characters that appear f times; read from the highest f down.

## Java template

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

## Worked trace

Input: `s = rat, t = tar`

| Move | State after the move |
|---|---|
| i=0 | r +1, t −1 |
| i=1 | a +1, a −1 |
| i=2 | t +1, r −1 → every count 0 → anagram |

## Common mistakes

- Recounting a window from scratch at every index (that is a fixed-window problem).
- `int[26]` when the input has uppercase letters or digits.
- Using this for a substring anagram inside a longer text. That is a fixed window. If you recount from scratch at every index you will time out.

## Complexity

O(n) time, O(alphabet) memory.

## Mutation to practise after the questions

The alphabet is Unicode. A length-26 array is wrong. Use a map, and say the cost.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Valid Anagram](ValidAnagram.java) | Easy | Are s and t anagrams? Counts, not a sort, unless you are explaining the baseline. | O(n) time |
| 2 | [Group Anagrams](GroupAnagrams.java) | Medium | Cluster strings that are anagrams of each other. The map key is the signature. Do not sort the groups more than the signature requires. | O(total chars) with counts |
| 3 | [First Unique Character](FirstUniqueCharacter.java) | Easy | Index of the first character that occurs once, or -1. Two passes. A single left-to-right scan cannot know uniqueness yet. | O(n) time |
| 4 | [Sort Characters By Frequency](SortCharactersByFrequency.java) | Medium | Reorder the string so higher frequency comes first. Ties can go either way unless the prompt says otherwise. A bucket of characters indexed by frequency is linear; a heap is fine and slower. | O(n) time with buckets |
