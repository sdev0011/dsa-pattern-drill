# Intervals > Line sweep

> **Signal:** How many intervals cover a point, what is the maximum depth, or where does the depth return to zero.  
> **Invariant (say this before you code):** Events are processed in time order. At the same timestamp, apply the tie-break the problem's closed/open rule requires before you read the depth.

## The idea

Turn every interval into two events: `+1` at its start and `-1` at its end. Sort the events by time and walk through them, keeping a running `depth`. Depth is the number of intervals open at that moment; its maximum is the number of rooms or groups needed. Wherever depth returns to 0, nobody is busy.

## When to use it

- "Minimum rooms", "minimum groups", "maximum overlap", "free time", "is any point covered k times?"
- Whenever merging would throw away the information you need (how many overlap at once).

## Step by step

1. For each interval, add {start, +1} and {end, -1}.
2. Sort by time. **At equal times decide the tie-break** (see below).
3. `depth = 0`. For each event: `depth += delta`, `best = max(best, depth)`.

## Loop condition and pointer moves

- Tie-break at equal times is the whole question:
  - Room frees at the end time ([1,5] and [5,10] share a room): process **-1 before +1**.
  - Closed intervals where touching conflicts ([1,5] and [5,8] intersect): process **+1 before -1**.
- Write the rule in a comment before sorting.

## Java template

```java
// Minimum rooms. Closed intervals. A touch at the same minute conflicts,
// so process +1 (start) before -1 (end) at the same time.
List<int[]> events = new ArrayList<>();
for (int[] iv : intervals) {
    events.add(new int[] { iv[0], 1 });
    events.add(new int[] { iv[1], -1 });
}
events.sort((p, r) -> p[0] != r[0]
    ? Integer.compare(p[0], r[0])
    : Integer.compare(r[1], p[1])); // +1 before -1
int depth = 0, best = 0;
for (int[] e : events) {
    depth += e[1];
    best = Math.max(best, depth);
}

// Free time: sort by start. A gap exists when the next start is after
// the running end of the merged busy region. That is merge, read the other way.
```

## Worked trace

Input: `[[0,5],[5,10],[2,7]], touch conflicts`

| Move | State after the move |
|---|---|
| sorted events | (0,+1) (2,+1) (5,+1) (5,−1) (7,−1) (10,−1) |
| depth | 1 → 2 → 3 → 2 → 1 → 0 |
| answer | best = 3 rooms (+1 read before −1 at minute 5) |

## Common mistakes

- The wrong tie-break: the answer is off by one exactly when intervals touch.
- Using a difference array sized to the largest time (10^9) instead of sorting events.
- Sorting ends before starts when a touch should still count as overlap, or the reverse. Write the tie-break in a comment before coding.

## Complexity

O(n log n) time, O(n) memory.

## Choose this, not Schedule by earliest end, when...

- Choose the sweep when all intervals must be hosted and the question is how many at once (rooms, packers, groups).
- Choose earliest-end when one resource picks a subset and you maximize the count.

## Mutation to practise after the questions

Each interval has a different weight and you need the covered length, not the depth. Store +w and -w, and add depth * (time - prevTime) only when depth > 0.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Meeting Rooms II](MeetingRoomsII.java) | Medium | Minimum rooms so every meeting is hosted. Touching endpoints share a room only if the statement says the room frees at end. Match the tie-break to that sentence. | O(n log n) time |
| 2 | [My Calendar III](MyCalendarIII.java) | Hard | After each added interval, return the maximum k such that some point is covered k times. n is a few hundred: resweeping is acceptable. A segment tree is the follow-up, not the first answer. | O(n^2) acceptable at the stated n |
| 3 | [Divide Intervals Into Minimum Groups](DivideIntervalsIntoMinimumGroups.java) | Medium | Same proof as Meeting Rooms II. If that is not obvious in half a minute, the pattern is not automatic yet. | O(n log n) time |
| 4 | [Employee Free Time](EmployeeFreeTime.java) | Hard | Each employee has sorted busy intervals. The common free time is every gap where the sweep depth is zero, excluding the unbounded ends. | O(n log n) time |
