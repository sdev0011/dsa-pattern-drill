# Two pointers > Read / write pointer

> **Signal:** Keep a subset of the array in place, stable, in one left-to-right pass.  
> **Invariant (say this before you code):** write <= read. a[0, write) is final. a[read, n) is unread. The middle is garbage.

## The idea

Two pointers move in the **same** direction. `read` visits every element once. `write` marks where the next element you want to **keep** should go. When `read` finds a keeper, copy it to `a[write]` and `write++`. Elements you do not keep are simply skipped and later overwritten.

Because `write` never moves faster than `read`, you never overwrite a value you have not read yet. That is why this works in place.

## When to use it

- "Remove ... in place", "move zeroes", "remove duplicates", "keep at most k copies".
- The kept elements must stay in their **original order** (stable).
- O(1) extra memory is required.

## Step by step

1. `write = 0`.
2. `for (read = 0; read < n; read++)`.
3. If `a[read]` should be kept: `a[write] = a[read]; write++`.
4. After the loop, `a[0..write)` holds the result and `write` is its length.
5. If the question needs the rest of the array cleaned up (Move Zeroes), fill `a[write..n)` afterwards.

## Loop condition and pointer moves

- The loop condition is just `read < n`: every element is read exactly once.
- `write` only moves when you keep something, so `write <= read` always holds.
- For "at most two copies" in a **sorted** array, compare with `a[write - 2]`, not `a[read - 1]`: you compare against what you have **kept**, not what you have read.

## Java template

```java
int write = 0;
for (int read = 0; read < a.length; read++) {
    if (keep(a[read])) {
        a[write++] = a[read];
    }
}
// a[0, write) is the kept prefix. Return write if the caller wants the new length.

// At most two copies: keep when write < 2 or a[read] != a[write - 2].
// The array must be sorted for that test.
```

## Worked trace

Input: `keep x != 0, a = [0, 1, 0, 3, 12]`

| Move | State after the move |
|---|---|
| read=0 | 0 dropped · write=0 · final a[0,0) = [] |
| read=1 | a[0]=1 · write=1 · final [1] |
| read=2 | 0 dropped · write=1 |
| read=3 | a[1]=3 · write=2 · final [1,3] |
| read=4 | a[2]=12 · write=3 · final [1,3,12]; fill rest with 0 |

## Common mistakes

- Comparing with `a[read - 1]` after earlier writes changed the array. Compare with the kept prefix.
- Forgetting the guard `write < 2` (or `write == 0`) before reading `a[write - 2]`.
- Swapping from both ends instead: that breaks the original order.
- Overwriting a value you have not read. This form is safe only because write never runs ahead of read.

## Complexity

O(n) time, O(1) extra memory.

## Mutation to practise after the questions

Require the kept elements to preserve order. A swap-from-both-ends partition breaks that; this template does not.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Move Zeroes](MoveZeroes.java) | Easy | Push zeros to the end. Non-zeros stay in order. In place. | O(n) time, O(1) extra |
| 2 | [Remove Element](RemoveElement.java) | Easy | Delete every copy of val in place. Return the new length. Order of kept values may change; the write pointer still works. | O(n) time, O(1) extra |
| 3 | [Remove Duplicates from Sorted Array](RemoveDuplicatesSortedArray.java) | Easy | Sorted array. Keep one copy of each value. Return the new length. | O(n) time, O(1) extra |
| 4 | [Remove Duplicates II](RemoveDuplicatesII.java) | Medium | Sorted array. Keep at most two copies of each value. The keep test compares against a[write - 2]. | O(n) time, O(1) extra |
