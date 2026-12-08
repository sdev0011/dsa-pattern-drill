# Prefix and difference > Difference array

> **Signal:** Many range updates, then one materialization. Or a timeline of +1 at start and -1 after end.  
> **Invariant (say this before you code):** diff[i] is the change that begins at i. The running sum of diff is the actual array. The -v lands at r + 1, which must be in bounds.

## The idea

To add v to every index in [l, r], do not touch every cell. Record that "+v starts at l" (`diff[l] += v`) and that "it stops after r" (`diff[r + 1] -= v`). After all updates, a running sum over diff rebuilds the real array. Each update is O(1), and the rebuild is one O(n) pass.

## When to use it

- Many range updates, then one final read of the array.
- Timelines: people alive per year, passengers in a car, seats per flight.
- If the coordinates are huge and sparse, use a sorted map (TreeMap) of events instead of an array.

## Step by step

1. `diff = new long[n + 1]` (one extra slot for `r + 1`).
2. For each update {l, r, v}: `diff[l] += v; diff[r + 1] -= v`.
3. `run = 0`; for i in 0..n-1: `run += diff[i]`, and that is the value at i.

## Loop condition and pointer moves

- The `-v` goes at `r + 1`, because the range includes r. For half-open ranges [from, to) it goes at `to`.
- Rebuild once, after all updates.

## Java template

```java
// updates are [l, r, v], inclusive
long[] diff = new long[n + 1];
for (int[] u : updates) {
    diff[u[0]] += u[2];
    diff[u[1] + 1] -= u[2];
}
long run = 0;
long[] result = new long[n];
for (int i = 0; i < n; i++) {
    run += diff[i];
    result[i] = a[i] + run;
}

// Sparse times (car pooling): do not allocate 1e9 cells.
// Store +passengers at from, -passengers at to, sort the keys, scan.
```

## Worked trace

Input: `n = 5, updates [1,3,+2], [2,4,+3]`

| Move | State after the move |
|---|---|
| apply | diff = [0, 2, 3, 0, −2, −3]  (size n + 1) |
| run i=0..4 | 0, 2, 5, 5, 3 |
| result | [0, 2, 5, 5, 3] |

## Common mistakes

- Allocating n instead of n + 1, so an update ending at n - 1 writes out of bounds.
- Putting `-v` at r instead of r + 1, which drops the last cell.
- Allocating an array of size 10^9 for sparse coordinates.
- Allocating n instead of n + 1, so a range that ends at n - 1 writes past the end or drops the close. Use long if updates can exceed 2^31.

## Complexity

O(n + updates) time, O(n) memory.

## Mutation to practise after the questions

You need the array after every prefix of the update list, online. One difference array no longer answers that; apply updates in order or use a tree.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Range Addition](RangeAddition.java) | Medium | Start from a zero array of length n. Apply inclusive range adds. Return the array. n and the update count can both be large, so do not loop each range. | O(n + updates) time |
| 2 | [Corporate Flight Bookings](CorporateFlightBookings.java) | Medium | Bookings add seats on inclusive flight ranges. Same template, different noun. If you do not recognize it in 20 seconds, redo Range Addition. | O(n + bookings) time |
| 3 | [Car Pooling](CarPooling.java) | Medium | Trips add passengers on a half-open road [from, to). Capacity must hold at every point. Times are sparse: sort events, do not allocate a cell per mile. | O(n log n) time |
| 4 | [Maximum Population Year](MaximumPopulationYear.java) | Easy | People are alive on an inclusive year range. The years are dense and tiny. A difference array of size 101 is the whole solution. Also write it as a sweep so both templates stay linked. | O(n + Y) time |
