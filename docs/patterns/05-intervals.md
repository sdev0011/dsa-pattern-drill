# 5. Intervals

**Signal.** Segments on a line that you merge, count, or select so they do not overlap.

```java
// Sort by the endpoint the proof uses.
// Merge: sort by start, compare to the last kept end.
// Schedule: sort by end, take the next interval that starts after freeAt.
// Overlap count: events of +1 at start and -1 at end, sort, scan.
```

## 5.1 Sort by start and merge

- **Signal:** Overlapping or touching segments should become one segment, or you only need to know whether any overlap exists.
- **Invariant:** The output list is sorted by start, and the last interval is the only one the next interval can touch.
- **Pitfall:** Using <= versus < . For closed intervals, end == next start is a touch. The problem statement decides if that merges. Do not guess.
- **Mutation:** You need the maximum number of intervals stacked at one time. Merging throws that information away. Switch to a sweep.

> **Choose this, not the neighbour, when...**  
> Choose merge when the output is the union of the segments, or only whether any overlap exists.  
> Choose the sweep when you need how deep the overlap gets; merging throws the depth away.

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

Trace: `[[1,3],[2,6],[8,10],[10,12]], merge on touch`

| move | state |
|---|---|
| [1,3] | out = [[1,3]] |
| [2,6] | 3 < 2? no → extend → [[1,6]] |
| [8,10] | 6 < 8 → new → [[1,6],[8,10]] |
| [10,12] | 10 < 10? no → touch merges → [[1,6],[8,12]] |

Drills:

- [Merge Intervals](../../src/main/java/drill/p05_intervals/s1_merge/MergeIntervals.java) (Medium): O(n log n) time
- [Insert Interval](../../src/main/java/drill/p05_intervals/s1_merge/InsertInterval.java) (Medium): O(n) time
- [Meeting Rooms](../../src/main/java/drill/p05_intervals/s1_merge/MeetingRooms.java) (Easy): O(n log n) time
- [Interval List Intersections](../../src/main/java/drill/p05_intervals/s1_merge/IntervalListIntersections.java) (Medium): O(n + m) time

## 5.2 Line sweep

- **Signal:** How many intervals cover a point, what is the maximum depth, or where does the depth return to zero.
- **Invariant:** Events are processed in time order. At the same timestamp, apply the tie-break the problem's closed/open rule requires before you read the depth.
- **Pitfall:** Sorting ends before starts when a touch should still count as overlap, or the reverse. Write the tie-break in a comment before coding.
- **Mutation:** Each interval has a different weight and you need the covered length, not the depth. Store +w and -w, and add depth * (time - prevTime) only when depth > 0.

> **Choose this, not the neighbour, when...**  
> Choose the sweep when all intervals must be hosted and the question is how many at once (rooms, packers, groups).  
> Choose earliest-end when one resource picks a subset and you maximize the count.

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

Trace: `[[0,5],[5,10],[2,7]], touch conflicts`

| move | state |
|---|---|
| sorted events | (0,+1) (2,+1) (5,+1) (5,−1) (7,−1) (10,−1) |
| depth | 1 → 2 → 3 → 2 → 1 → 0 |
| answer | best = 3 rooms (+1 read before −1 at minute 5) |

Drills:

- [Meeting Rooms II](../../src/main/java/drill/p05_intervals/s2_sweep/MeetingRoomsII.java) (Medium): O(n log n) time
- [My Calendar III](../../src/main/java/drill/p05_intervals/s2_sweep/MyCalendarIII.java) (Hard): O(n^2) acceptable at the stated n
- [Divide Intervals Into Minimum Groups](../../src/main/java/drill/p05_intervals/s2_sweep/DivideIntervalsIntoMinimumGroups.java) (Medium): O(n log n) time
- [Employee Free Time](../../src/main/java/drill/p05_intervals/s2_sweep/EmployeeFreeTime.java) (Hard): O(n log n) time

## 5.3 Schedule by earliest end

- **Signal:** Take as many non-overlapping intervals as possible, or delete as few as possible so the rest do not overlap.
- **Invariant:** Among the intervals that do not conflict with the ones already taken, the one that ends soonest leaves the most room. Sort by end.
- **Pitfall:** Sorting by start. That fails when a long early interval blocks several short ones.
- **Mutation:** Each taken interval produces a value, not a count of 1. Earliest-end is no longer optimal. That is weighted interval scheduling: sort by end, binary search the previous compatible, then DP.

> **Choose this, not the neighbour, when...**  
> Choose earliest-end scheduling when there is one resource and you want the most intervals it can serve (activity selection).  
> Choose the sweep when every interval must be served and you want the fewest resources (maximum depth).

```java
Arrays.sort(intervals, (x, y) -> Integer.compare(x[1], y[1]));
int taken = 0;
int freeAt = Integer.MIN_VALUE;
for (int[] iv : intervals) {
    if (iv[0] >= freeAt) { // >= if touching is allowed
        taken++;
        freeAt = iv[1];
    }
}
// Minimum deletions = n - taken. Same scan.
```

Trace: `by end: [1,4] [3,5] [0,6] [5,7] [8,9]`

| move | state |
|---|---|
| [1,4] | take · freeAt 4 |
| [3,5], [0,6] | start < 4 → skip both |
| [5,7] | 5 ≥ 4 → take · freeAt 7 |
| [8,9] | take · taken 3, deletions 5 − 3 = 2 |

Drills:

- [Non-overlapping Intervals](../../src/main/java/drill/p05_intervals/s3_schedule/NonOverlappingIntervals.java) (Medium): O(n log n) time
- [Minimum Number of Arrows](../../src/main/java/drill/p05_intervals/s3_schedule/MinimumArrowsToBurstBalloons.java) (Medium): O(n log n) time
- [Maximum Length of Pair Chain](../../src/main/java/drill/p05_intervals/s3_schedule/MaximumLengthOfPairChain.java) (Medium): O(n log n) time
- [Activity selection, one packer](../../src/main/java/drill/p05_intervals/s3_schedule/ActivitySelectionOnePacker.java) (Medium): O(n log n) time
