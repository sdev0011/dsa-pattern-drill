# Trie and string match > Rolling hash and KMP

> **Signal:** Find a pattern in a text, the longest duplicated substring, or any equality of two slices. You do not need the dictionary structure.  
> **Invariant (say this before you code):** A single mod can collide. For a yes/no match, confirm the slice when the hash hits, or use two mods. The interview accepts one mod if you mention the collision.

## The idea

**Rolling hash**: turn a substring into a number, `hash = s[0]*B^(L-1) + ... + s[L-1]` (mod a large prime), so that sliding the window one step is O(1) (remove the leading character, multiply by B, add the new character). Equal hashes almost always mean equal strings; confirm with a direct comparison.

**KMP**: build `pi[i]` = the length of the longest proper prefix of the pattern that is also a suffix of `pattern[0..i]`. When a mismatch happens, `pi` tells you how much of the pattern is still matched, so the text pointer never moves backward.

## When to use it

- Find a pattern in a text in O(n + m); repeated substrings of a fixed length.
- Longest duplicate substring (binary search on the length + rolling hash).
- Longest prefix that is also a suffix (that is exactly `pi[n - 1]`).

## Step by step

1. KMP table: `for (i = 1, len = 0; i < m; )`: on a match `pi[i++] = ++len`; else if `len > 0`, `len = pi[len - 1]`; else `i++`.
2. KMP search: the same loop, but over the text, comparing against the pattern; when `j == m`, a match ends at i.
3. Rolling hash: precompute prefix hashes and powers; `hash(l, r) = h[r] - h[l] * pow[r - l]` (mod), normalised to be non-negative.

## Loop condition and pointer moves

- In KMP, `i` (the text pointer) never decreases. Only `len` / `j` falls back.
- Java's `%` can return a negative number; add MOD after subtracting.

## Java template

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

## Worked trace

Input: `pi of "aabaaab"`

| Move | State after the move |
|---|---|
| i=1..3 | pi = [0, 1, 0, 1]  (mismatch at b falls back to 0) |
| i=4 | a matches p[1] → 2 |
| i=5 | a ≠ p[2]=b → len = pi[1] = 1 → a matches → 2 |
| i=6 | b matches p[2] → 3 · pi = [0,1,0,1,2,2,3] |

## Common mistakes

- Trusting a hash match without comparing the characters.
- Overflow: use a long and reduce after every multiplication.
- Java % of a negative number is negative. Normalize after every subtraction. Also h[l] * base^(r-l) must be reduced; with MOD = 1e9+7 the product of two reduced values still fits in a signed 64-bit long.

## Complexity

KMP O(n + m). Rolling hash O(n) per length (O(n log n) with binary search on the length).

## Mutation to practise after the questions

The pattern has wildcards. A plain hash equality fails. KMP also fails. Say so; the fallback is a scan, or a hash per wildcard class if the wildcard set is tiny.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Find the Index of the First Occurrence](FirstOccurrence.java) | Easy | Needle in a haystack. Write KMP, or a rolling hash with a direct compare on a hit. The O(nm) scan is the baseline you should be able to beat. | O(n + m) time |
| 2 | [Repeated DNA Sequences](RepeatedDNASequences.java) | Medium | A string of A/C/G/T. Return every substring of length 10 that occurs more than once. A rolling hash or an encoded 20-bit key (2 bits per base) both work. A set of seen hashes and a set of emitted answers. | O(n) time |
| 3 | [Longest Duplicate Substring](LongestDuplicateSubstring.java) | Hard | Longest substring that appears at least twice. Binary search the length. For a fixed length, rolling-hash every window and look for a repeated hash, then confirm the characters. n can be 1e5, so the O(n^2) DP is out. | O(n log n) hashes |
| 4 | [Longest Happy Prefix](LongestHappyPrefix.java) | Hard | Longest proper prefix that is also a suffix. That is exactly pi[n - 1] from the KMP table, not a hash. Return the slice, not the length. | O(n) time |
