# Intervals > Sort by start and merge

> **Signal:** Overlapping or touching segments should become one segment, or you only need to know whether any overlap exists.  
> **Invariant (say this before you code):** The output list is sorted by start, and the last interval is the only one the next interval can touch.

## The idea

Sort the intervals by start. Walk through them, keeping a result list. Because the list is sorted by start, the next interval can only overlap the **last** interval in the result. If it does, extend that last interval's end; if not, append the next interval as a new one.

## When to use it

- "Merge overlapping intervals", "insert an interval", "can one person attend all meetings?"
- Intersections of two sorted lists (a two-pointer variant: advance whichever interval ends first).

## Step by step

1. Sort by start: `Arrays.sort(a, (x, y) -> Integer.compare(x[0], y[0]))`.
2. For each interval cur: if the result is empty or `last.end < cur.start`, append a copy of cur.
3. Otherwise they overlap: `last.end = max(last.end, cur.end)`.
4. Return the result list.

## Loop condition and pointer moves

- `last.end < cur.start` means a **gap**, so start a new interval. With this test, touching intervals ([1,4] and [4,5]) merge. Use `<=` if touching intervals must stay separate.
- Take the **max** of the ends: a later interval can sit completely inside the current one.

## Java template

```java
Arrays.sort(intervals, (x, y) -> Integer.compare(x[0], y[0]));
List<int[]> out = new ArrayList<>();
for (int[] cur : intervals) {
    if (out.isEmpty() || out.get(out.size() - 1)[1] < cur[0]) {
        out.add(new int[] { cur[0], cur[1] }); // FIXED: with <, touching [1,2] and [2,3] MERGE
        // use <= instead if touching intervals must stay apart
    } else {
        int[] last = out.get(out.size() - 1);
        last[1] = Math.max(last[1], cur[1]);
    }
}

// Insert: append the new interval, then run the same merge. O(n log n).
// A linear insert that merges only the overlapped run is O(n) if the list is already sorted.
// Two-list intersection: both sorted. Advance the side that ends first.
```

## Worked trace

Input: `[[1,3],[2,6],[8,10],[10,12]], merge on touch`

| Move | State after the move |
|---|---|
| [1,3] | out = [[1,3]] |
| [2,6] | 3 < 2? no → extend → [[1,6]] |
| [8,10] | 6 < 8 → new → [[1,6],[8,10]] |
| [10,12] | 10 < 10? no → touch merges → [[1,6],[8,12]] |

## Common mistakes

- Forgetting to sort first.
- Setting `last.end = cur.end` instead of the max.
- Writing the comparator as `x[0] - y[0]`, which overflows for large values.
- Using <= versus < . For closed intervals, end == next start is a touch. The problem statement decides if that merges. Do not guess.

## Complexity

O(n log n) for the sort, then O(n). O(n) for the output.

## Choose this, not Line sweep, when...

- Choose merge when the output is the union of the segments, or only whether any overlap exists.
- Choose the sweep when you need how deep the overlap gets; merging throws the depth away.

## Mutation to practise after the questions

You need the maximum number of intervals stacked at one time. Merging throws that information away. Switch to a sweep.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Merge Intervals](MergeIntervals.java) | Medium | Closed intervals. Merge every pair that overlaps or touches. Return the merged list. | O(n log n) time |
| 2 | [Insert Interval](InsertInterval.java) | Medium | The list is already sorted and disjoint. Insert one interval and merge only what it touches. Do not sort if you can write the linear scan. | O(n) time |
| 3 | [Meeting Rooms](MeetingRooms.java) | Easy | Can one person attend every meeting? After sorting by start, any overlap of a meeting with the previous end is a no. | O(n log n) time |
| 4 | [Interval List Intersections](IntervalListIntersections.java) | Medium | Two lists, each internally disjoint and sorted. Return their intersections. Advance the list whose current interval ends first. | O(n + m) time |
