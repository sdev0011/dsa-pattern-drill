# Bits > XOR cancellation

> **Signal:** Every value appears a fixed number of times except one or two outliers. Linear time, constant memory, no sort.  
> **Invariant (say this before you code):** xor is its own inverse. A bit that appears an even number of times ends at 0. Two outliers leave xor = a xor b, which is nonzero, so some bit differs and splits them into two groups.

## The idea

XOR has three useful properties: `x ^ x = 0`, `x ^ 0 = x`, and the order of the operations does not matter. So XOR-ing every number together cancels all the pairs and leaves the single number.

With two single numbers p and q, the XOR of everything is `p ^ q`, which is not 0, so some bit differs between p and q. Split all numbers by that bit, XOR each group separately, and you get p and q.

## When to use it

- Single Number, Missing Number, Single Number III (two singles).
- Single Number II (every value three times): count each bit modulo 3 instead.

## Step by step

1. `x = 0; for (v : nums) x ^= v;`
2. Two singles: `bit = x & -x` (the lowest set bit); XOR the numbers with that bit into p and the rest into q.
3. Three copies: track `ones` and `twos` with `ones = (ones ^ v) & ~twos; twos = (twos ^ v) & ~ones`.

## Loop condition and pointer moves

- One pass for one single; two passes for two singles.
- Missing number: XOR all indexes 0..n with all values; what is left is the missing one.

## Java template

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

## Worked trace

Input: `two uniques in [1, 2, 1, 3, 2, 5]`

| Move | State after the move |
|---|---|
| xor all | 3 ^ 5 = 6 (110) |
| bit = 6 & −6 | 2 (010) |
| split | bit clear: 1,1,5 → 5 · bit set: 2,3,2 → 3 |

## Common mistakes

- Using plain XOR when the others appear three times (a bit survives 3 copies).
- `x & -x` for Integer.MIN_VALUE is MIN_VALUE itself, which is still fine: it is a single set bit.
- Using the plain xor for the mod-3 problem (Single Number II). A bit can remain set after three copies. Count bits mod 3, or use the ones/twos automaton.

## Complexity

O(n) time, O(1) memory.

## Mutation to practise after the questions

Three outliers, or the repeated count is not constant. The split by one bit no longer isolates them.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Single Number](SingleNumber.java) | Easy | Every element appears twice except one. Return it. Constant extra memory, so a set is the baseline you then replace. | O(n) time, O(1) extra |
| 2 | [Missing Number](MissingNumber.java) | Easy | Array contains n distinct numbers from 0..n except one. xor the indexes and the values, or use the closed sum. Watch overflow on the sum formula; xor does not overflow. | O(n) time, O(1) extra |
| 3 | [Single Number II](SingleNumberII.java) | Medium | Every element appears three times except one. Constant memory. The ones/twos bit automaton, or a count per bit mod 3. | O(n) time, O(1) extra |
| 4 | [Single Number III](SingleNumberIII.java) | Medium | Two elements appear once, every other element twice. Return the two uniques. Split by a bit that is set in the xor of everything. | O(n) time, O(1) extra |
