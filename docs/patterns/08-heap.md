# 8. Heaps

**Signal.** Top k, a running median, or a merge of k sorted sequences. The heap size is the constraint, not the input size.

```java
// A size-k heap stores the winners.
// The top is the worst winner, so it is the first to be evicted.
// k smallest -> max-heap of size k.
// k largest  -> min-heap of size k.
```

## 8.1 Size-k heap

- **Signal:** You need k extreme elements and you do not need the whole array sorted.
- **Invariant:** After every insertion, the heap has at most k elements, and they are the k best seen so far. The top is the easiest to kick out.
- **Pitfall:** Using a max-heap to find the k largest. That keeps the largest at the top, so polling throws away a winner. Flip the comparator.
- **Mutation:** k = n, or you need the elements in fully sorted order of all n. The heap bound becomes n log n, same as sorting, so just sort.

```java
// k smallest. Max-heap of size k: the largest of the small ones sits on top.
PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
for (int x : a) {
    pq.offer(x);
    if (pq.size() > k) pq.poll();
}

// k most frequent: count in a map first.
// Heap ordered by frequency ascending, size k, same eviction idea.
// Points closest to origin: order the heap by distance, evict the farthest.
```

Trace: `2 smallest of [5, 1, 4, 2], max-heap`

| move | state |
|---|---|
| 5, 1 | heap {5, 1} |
| 4 | {5,4,1} size 3 → poll 5 → {4,1} |
| 2 | {4,2,1} → poll 4 → {2,1} |

Drills:

- [Kth Largest Element in an Array](../../src/main/java/drill/p08_heap/s1_topk/KthLargestElement.java) (Medium): O(n log k) heap, or O(n) average quickselect
- [Top K Frequent Elements](../../src/main/java/drill/p08_heap/s1_topk/TopKFrequentElements.java) (Medium): O(n log k) time
- [K Closest Points to Origin](../../src/main/java/drill/p08_heap/s1_topk/KClosestPointsToOrigin.java) (Medium): O(n log k) time
- [Kth Largest in a Stream](../../src/main/java/drill/p08_heap/s1_topk/KthLargestInStream.java) (Easy): O(log k) per add

## 8.2 Two heaps

- **Signal:** A running median, or two ordered sets that must stay balanced (affordable projects versus best profit).
- **Invariant:** lo is a max-heap of the smaller half, hi is a min-heap of the larger half. Sizes differ by at most one. Every value in lo is <= every value in hi.
- **Pitfall:** Rebalancing before the new value is in a heap, or averaging two ints in int arithmetic so the median truncates. Cast one side to double.
- **Mutation:** The window slides and you must delete an arbitrary value, not the top. Lazy-delete: a map of pending removals, and pop a top only when it is pending.

```java
PriorityQueue<Integer> lo = new PriorityQueue<>(Collections.reverseOrder());
PriorityQueue<Integer> hi = new PriorityQueue<>();
void add(int x) {
    if (lo.isEmpty() || x <= lo.peek()) lo.offer(x);
    else hi.offer(x);
    if (lo.size() > hi.size() + 1) hi.offer(lo.poll());
    else if (hi.size() > lo.size()) lo.offer(hi.poll());
}
double median() {
    if (lo.size() > hi.size()) return lo.peek();
    return (lo.peek() + (double) hi.peek()) / 2.0;
}

// IPO shape, not a median: min-heap of projects by capital required.
// Move every project you can now afford into a max-heap of profits. Take the best.
// That is still two heaps, with a different invariant. Say the invariant before coding.
```

Trace: `add 5, 2, 8`

| move | state |
|---|---|
| add 5 | lo [5] · hi [] · median 5 |
| add 2 | lo [5,2] too big → move 5 → lo [2], hi [5] · median 3.5 |
| add 8 | hi [5,8] bigger → move 5 → lo [5,2], hi [8] · median 5 |

Drills:

- [Find Median from Data Stream](../../src/main/java/drill/p08_heap/s2_median/FindMedianFromDataStream.java) (Hard): O(log n) add, O(1) median
- [Sliding Window Median](../../src/main/java/drill/p08_heap/s2_median/SlidingWindowMedian.java) (Hard): O(n log k) time
- [IPO](../../src/main/java/drill/p08_heap/s2_median/IPO.java) (Hard): O(n log n) time
- [Minimum Cost to Hire K Workers](../../src/main/java/drill/p08_heap/s2_median/MinimumCostToHireKWorkers.java) (Hard): O(n log n) time

## 8.3 K-way merge

- **Signal:** k sorted lists, or a sorted matrix, and you repeatedly need the next smallest head.
- **Invariant:** The heap holds at most one unused node from each list: the current head. Polling a head pushes that list's successor.
- **Pitfall:** Pushing every element up front (that is just heap-sort) or offering an empty list. Also using the list node as a heap key without a tie-break, which is fine for values but unstable if you need the list index.
- **Mutation:** The lists are not sorted. A heap does not fix that. Sort each list first and say the extra cost.

```java
// lists[i] is sorted ascending. Heap entries are {value, listIndex, indexInList}.
PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(e -> e[0]));
for (int i = 0; i < lists.length; i++) {
    if (lists[i].length > 0) pq.offer(new int[] { lists[i][0], i, 0 });
}
List<Integer> out = new ArrayList<>();
while (!pq.isEmpty()) {
    int[] cur = pq.poll();
    out.add(cur[0]);
    int ni = cur[2] + 1;
    if (ni < lists[cur[1]].length) {
        pq.offer(new int[] { lists[cur[1]][ni], cur[1], ni });
    }
}
// Kth smallest in a row-and-column sorted matrix: the same merge over n rows.
// Stop after you have polled k elements. Do not materialize the rest.
```

Trace: `[1,4], [2,5], [3]`

| move | state |
|---|---|
| seed | heap {1, 2, 3} (one head per list) |
| poll 1 | push 4 → {2,3,4} |
| poll 2 | push 5 → {3,4,5} |
| poll 3, 4, 5 | out 1,2,3,4,5 |

Drills:

- [Merge K Sorted Lists](../../src/main/java/drill/p08_heap/s3_kway/MergeKSortedLists.java) (Hard): O(n log k) time
- [Kth Smallest Element in a Sorted Matrix](../../src/main/java/drill/p08_heap/s3_kway/KthSmallestInSortedMatrix.java) (Medium): O(k log n) heap, or O(n log(max-min) * log n) search
- [Smallest Range Covering K Lists](../../src/main/java/drill/p08_heap/s3_kway/SmallestRangeCoveringKLists.java) (Hard): O(n log k) time
- [Find K Pairs with Smallest Sums](../../src/main/java/drill/p08_heap/s3_kway/FindKPairsWithSmallestSums.java) (Medium): O(k log k) time
