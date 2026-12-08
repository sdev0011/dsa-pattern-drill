# 5. Intervals

**When you see this:** Segments on a line that you merge, count, or select so they do not overlap.

## The shared shape

```java
// Sort by the endpoint the proof uses.
// Merge: sort by start, compare to the last kept end.
// Schedule: sort by end, take the next interval that starts after freeAt.
// Overlap count: events of +1 at start and -1 at end, sort, scan.
```

## Which subpattern?

**Merge** (sort by start) when overlapping intervals should become one. **Line sweep** (+1 at start, -1 at end) when you need how many intervals overlap at once: rooms, groups, free time. **Schedule by earliest end** (sort by end) when one resource picks as many non-overlapping intervals as possible.

| Subpattern | Reach for it when |
|---|---|
| [Sort by start and merge](s1_merge/README.md) | Overlapping or touching segments should become one segment, or you only need to know whether any overlap exists. |
| [Line sweep](s2_sweep/README.md) | How many intervals cover a point, what is the maximum depth, or where does the depth return to zero. |
| [Schedule by earliest end](s3_schedule/README.md) | Take as many non-overlapping intervals as possible, or delete as few as possible so the rest do not overlap. |

## Recognition check

> Meetings are intervals. What is the minimum number of rooms so every meeting is hosted?

<details><summary>Answer</summary>

This is depth, not a merge. A sweep of +1 and -1, or a heap of end times. Merging the intervals answers a different question.

</details>

Work through the subpattern folders in order. Each one has its own README with the template, then four questions.
