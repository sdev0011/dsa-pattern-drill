# 15. Bits

**Signal.** Pairs cancel, n is at most 20, or the statement talks about bits, powers of two, or parity.

```java
// xor cancels two copies of the same number.
// x & (x - 1) drops the lowest set bit.
// x & -x isolates that bit.
// Masks enumerate subsets when n <= 20. Past that, say no.
```

## 15.1 XOR cancellation

- **Signal:** Every value appears a fixed number of times except one or two outliers. Linear time, constant memory, no sort.
- **Invariant:** xor is its own inverse. A bit that appears an even number of times ends at 0. Two outliers leave xor = a xor b, which is nonzero, so some bit differs and splits them into two groups.
- **Pitfall:** Using the plain xor for the mod-3 problem (Single Number II). A bit can remain set after three copies. Count bits mod 3, or use the ones/twos automaton.
- **Mutation:** Three outliers, or the repeated count is not constant. The split by one bit no longer isolates them.

```java
// One unique, every other value appears twice.
int xor = 0;
for (int x : a) xor ^= x;
return xor;

// Two uniques. xor = p xor q, which is not zero.
int bit = xor & -xor; // a bit where p and q differ
int p = 0, q = 0;
for (int x : a) {
    if ((x & bit) == 0) p ^= x;
    else q ^= x;
}

// One unique, every other value appears three times.
int ones = 0, twos = 0;
for (int x : a) {
    ones = (ones ^ x) & ~twos;
    twos = (twos ^ x) & ~ones;
}
return ones;
```

Trace: `two uniques in [1, 2, 1, 3, 2, 5]`

| move | state |
|---|---|
| xor all | 3 ^ 5 = 6 (110) |
| bit = 6 & −6 | 2 (010) |
| split | bit clear: 1,1,5 → 5 · bit set: 2,3,2 → 3 |

Drills:

- [Single Number](../../src/main/java/drill/p15_bits/s1_xor/SingleNumber.java) (Easy): O(n) time, O(1) extra
- [Missing Number](../../src/main/java/drill/p15_bits/s1_xor/MissingNumber.java) (Easy): O(n) time, O(1) extra
- [Single Number II](../../src/main/java/drill/p15_bits/s1_xor/SingleNumberII.java) (Medium): O(n) time, O(1) extra
- [Single Number III](../../src/main/java/drill/p15_bits/s1_xor/SingleNumberIII.java) (Medium): O(n) time, O(1) extra

## 15.2 Bitmasks

- **Signal:** n <= 20, or you need every subset, or a state is a set of visited nodes or used letters.
- **Invariant:** The mask is the set. Bit i set means element i is in. Submasks of a mask m are enumerated by x = (x - 1) & m, starting from x = m, and stopping after x = 0.
- **Pitfall:** 1 << n in a 32-bit int when n >= 31. Use 1L << n only if you truly need bit 31 or higher, and do not shift a 1 into the sign bit and then use it as an array length.
- **Mutation:** n is 40. A mask of visited items is impossible. Say the bound and look for a different state (meet in the middle splits 40 into two 20s).

```java
// All subset sums, n <= 20.
int n = a.length;
int N = 1 << n;
int[] sum = new int[N];
for (int mask = 0; mask < N; mask++) {
    for (int i = 0; i < n; i++) {
        if ((mask & (1 << i)) != 0) sum[mask] += a[i];
    }
}
// Faster subset sums: for mask in 1..N-1, take lowbit, sum[mask] = sum[mask ^ low] + a[bit].

// Word signatures: sig |= 1 << (c - 'a'). Two words share a letter iff (sig[i] & sig[j]) != 0.

// Visit every node, n <= 20, unweighted: BFS on (node, mask).
// Encode state as node * (1 << n) + mask. Start from every node with its own bit set
// if the start is free, or from node 0 if the prompt fixes the start.
```

Trace: `a = [2, 3, 5]`

| move | state |
|---|---|
| mask 001..011 | sums 2, 3, 5 |
| mask 100..111 | sums 5, 7, 8, 10 |
| note | mask 011 = {2,3}, mask 101 = {2,5} |

Drills:

- [Subsets, bitmask build](../../src/main/java/drill/p15_bits/s2_mask/SubsetsBitmask.java) (Medium): O(n * 2^n) time
- [Maximum Product of Word Lengths](../../src/main/java/drill/p15_bits/s2_mask/MaximumProductOfWordLengths.java) (Medium): O(n^2 + total chars) time
- [Can I Win](../../src/main/java/drill/p15_bits/s2_mask/CanIWin.java) (Medium): O(2^n * n) time
- [Shortest Path Visiting All Nodes](../../src/main/java/drill/p15_bits/s2_mask/ShortestPathVisitingAllNodes.java) (Hard): O(n^2 * 2^n) time

## 15.3 Lowest bit and ranges

- **Signal:** Count bits, test a power of two, or a property that holds across a contiguous integer range.
- **Invariant:** x & (x - 1) clears the lowest set bit and is the loop that counts bits. A power of two is positive and loses its only bit in that operation, so the result is 0.
- **Pitfall:** Calling n & (n - 1) == 0 a power-of-two test without excluding 0 and negatives. 0 passes the bit test and is not a power of two.
- **Mutation:** The range AND is not a bit count. While the range endpoints differ, the trailing bit that differs will be 0 in the answer. Strip the low bit of the right endpoint until it is <= the left, or shift both until they match.

```java
int bitCount(int x) {
    int c = 0;
    while (x != 0) { x &= x - 1; c++; }
    return c;
}
boolean powerOfTwo(int n) {
    return n > 0 && (n & (n - 1)) == 0;
}
int lowbit(int x) { return x & -x; }

// Bitwise AND of every number in [left, right].
int rangeAnd(int left, int right) {
    int shift = 0;
    while (left < right) {
        left >>= 1;
        right >>= 1;
        shift++;
    }
    return left << shift;
}
```

Trace: `rangeAnd(5, 7)`

| move | state |
|---|---|
| 101 vs 111 | differ → shift: 10 vs 11, shift 1 |
| 10 vs 11 | differ → shift: 1 vs 1, shift 2 |
| equal | 1 << 2 = 4  (5 & 6 & 7 = 4) |

Drills:

- [Number of 1 Bits](../../src/main/java/drill/p15_bits/s3_lowbit/NumberOf1Bits.java) (Easy): O(number of set bits)
- [Counting Bits](../../src/main/java/drill/p15_bits/s3_lowbit/CountingBits.java) (Easy): O(n) time
- [Power of Two](../../src/main/java/drill/p15_bits/s3_lowbit/PowerOfTwo.java) (Easy): O(1) time
- [Bitwise AND of Numbers Range](../../src/main/java/drill/p15_bits/s3_lowbit/BitwiseANDOfNumbersRange.java) (Medium): O(1) or O(32) time
