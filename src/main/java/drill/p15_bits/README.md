# 15. Bits

**When you see this:** Pairs cancel, n is at most 20, or the statement talks about bits, powers of two, or parity.

## The shared shape

```java
// xor cancels two copies of the same number.
// x & (x - 1) drops the lowest set bit.
// x & -x isolates that bit.
// Masks enumerate subsets when n <= 20. Past that, say no.
```

## Which subpattern?

**XOR** when values appear in pairs or triples except for one or two. **Bitmasks** when n is at most about 20 and the state is "which items are used". **Lowest bit / ranges** for counting set bits, powers of two, and AND or OR over ranges.

| Subpattern | Reach for it when |
|---|---|
| [XOR cancellation](s1_xor/README.md) | Every value appears a fixed number of times except one or two outliers. Linear time, constant memory, no sort. |
| [Bitmasks](s2_mask/README.md) | n <= 20, or you need every subset, or a state is a set of visited nodes or used letters. |
| [Lowest bit and ranges](s3_lowbit/README.md) | Count bits, test a power of two, or a property that holds across a contiguous integer range. |

## Recognition check

> Every element appears twice except one. Linear time, constant extra memory. Then a variant where the others appear three times.

<details><summary>Answer</summary>

Twice is a plain xor. Three times is not; a bit can survive three copies. Count mod 3, or the ones/twos automaton.

</details>

Work through the subpattern folders in order. Each one has its own README with the template, then four questions.
