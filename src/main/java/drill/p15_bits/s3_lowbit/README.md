# Bits > Lowest bit and ranges

> **Signal:** Count bits, test a power of two, or a property that holds across a contiguous integer range.  
> **Invariant (say this before you code):** x & (x - 1) clears the lowest set bit and is the loop that counts bits. A power of two is positive and loses its only bit in that operation, so the result is 0.

## The idea

`x & (x - 1)` clears the lowest set bit of x. Repeating it until x is 0 counts the set bits (Kernighan's trick). A power of two has exactly one set bit, so `n > 0 && (n & (n - 1)) == 0`. `x & -x` isolates the lowest set bit. For the AND of a whole range, any bit that changes somewhere in the range becomes 0, so the answer is the **common prefix** of left and right: shift both right until they are equal, then shift back.

## When to use it

- Number of 1 bits, counting bits for 0..n, power of two, AND of a range.

## Step by step

1. Count bits: `while (x != 0) { x &= x - 1; c++; }`
2. Counting bits for all i: `dp[i] = dp[i & (i - 1)] + 1`.
3. Range AND: `while (left < right) { left >>= 1; right >>= 1; shift++; } return left << shift;`

## Loop condition and pointer moves

- The Kernighan loop runs once per set bit, so it works for negative numbers too (at most 32 steps).
- Use `>>>` (unsigned shift) if you shift a negative number toward 0.

## Java template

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

## Worked trace

Input: `rangeAnd(5, 7)`

| Move | State after the move |
|---|---|
| 101 vs 111 | differ → shift: 10 vs 11, shift 1 |
| 10 vs 11 | differ → shift: 1 vs 1, shift 2 |
| equal | 1 << 2 = 4  (5 & 6 & 7 = 4) |

## Common mistakes

- Calling `(n & (n - 1)) == 0` a power-of-two test without checking `n > 0` (0 passes the bit test).
- Looping from left to right over the range; it can be 2^31 numbers.
- Calling n & (n - 1) == 0 a power-of-two test without excluding 0 and negatives. 0 passes the bit test and is not a power of two.

## Complexity

O(1) or O(32) per number; O(n) for counting bits.

## Mutation to practise after the questions

The range AND is not a bit count. While the range endpoints differ, the trailing bit that differs will be 0 in the answer. Strip the low bit of the right endpoint until it is <= the left, or shift both until they match.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Number of 1 Bits](NumberOf1Bits.java) | Easy | Count the set bits of an unsigned 32-bit value. The Kernighan loop. In Java, use >>> or treat the input as unsigned so a leading 1 does not sign-extend a loop. | O(number of set bits) |
| 2 | [Counting Bits](CountingBits.java) | Easy | For every i from 0 to n, the number of set bits. dp[i] = dp[i & (i - 1)] + 1, or dp[i >> 1] plus the low bit. One pass, no per-number loop required. | O(n) time |
| 3 | [Power of Two](PowerOfTwo.java) | Easy | True iff n is 2^k for k >= 0. Reject n <= 0. The single-bit test is the answer; a loop that divides by 2 is the baseline. | O(1) time |
| 4 | [Bitwise AND of Numbers Range](BitwiseANDOfNumbersRange.java) | Medium | AND of every integer in [left, right]. The bits that differ inside the range die. Shift until left == right, then shift back. | O(1) or O(32) time |
