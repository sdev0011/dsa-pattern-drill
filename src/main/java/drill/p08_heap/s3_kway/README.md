# Heaps > K-way merge

> **Signal:** k sorted lists, or a sorted matrix, and you repeatedly need the next smallest head.  
> **Invariant (say this before you code):** The heap holds at most one unused node from each list: the current head. Polling a head pushes that list's successor.

## The idea

To merge k sorted lists, keep a min-heap holding the **current head** of each list, at most one item per list. Poll the smallest, append it to the output, and push the next element from the same list. The heap never holds more than k items, so each step costs O(log k).

## When to use it

- Merge k sorted lists or arrays.
- Kth smallest in a matrix whose rows are sorted (stop after k polls).
- Smallest range covering one value from each of k lists.
- k smallest pairs from two sorted arrays.

## Step by step

1. Push `{value, listIndex, indexInList}` for the first element of every non-empty list.
2. While the heap is not empty: poll the smallest, output it, and push `{next value, same list, index + 1}` if that list has more.
3. For "kth smallest", stop after k polls.

## Loop condition and pointer moves

- Only push the successor of the item you just polled. Pushing everything up front is just a heap sort.
- For smallest range, also track the current maximum among the heap items: the range is [heap top, max].

## Java template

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

## Worked trace

Input: `[1,4], [2,5], [3]`

| Move | State after the move |
|---|---|
| seed | heap {1, 2, 3} (one head per list) |
| poll 1 | push 4 → {2,3,4} |
| poll 2 | push 5 → {3,4,5} |
| poll 3, 4, 5 | out 1,2,3,4,5 |

## Common mistakes

- Pushing empty lists or null nodes.
- Forgetting a tie-break when stability (warehouse order) matters.
- Pushing every element up front (that is just heap-sort) or offering an empty list. Also using the list node as a heap key without a tie-break, which is fine for values but unstable if you need the list index.

## Complexity

O(N log k) time, where N is the total number of elements. O(k) memory.

## Mutation to practise after the questions

The lists are not sorted. A heap does not fix that. Sort each list first and say the extra cost.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Merge K Sorted Lists](MergeKSortedLists.java) | Hard | k linked lists, each sorted. Return one sorted list. Heap of list heads, or merge by halves. State both: O(n log k) and O(n log k) with a better constant for the halving merge. | O(n log k) time |
| 2 | [Kth Smallest Element in a Sorted Matrix](KthSmallestInSortedMatrix.java) | Medium | Rows and columns are each sorted. The matrix is not fully sorted. K-way merge of the rows, stop at k. Binary search on the value is the other valid answer; know which constraints favor which. | O(k log n) heap, or O(n log(max-min) * log n) search |
| 3 | [Smallest Range Covering K Lists](SmallestRangeCoveringKLists.java) | Hard | Each list is sorted. Pick a window [L, R] that contains at least one value from every list, minimize R - L. K-way merge while a counter tracks how many lists are present; shrink the left side of the included prefix. | O(n log k) time |
| 4 | [Find K Pairs with Smallest Sums](FindKPairsWithSmallestSums.java) | Medium | Two sorted arrays. The k pairs (one from each) with the smallest sums. Heap starts at (0,0) and pushes the two neighbors. Do not enumerate n*m. | O(k log k) time |
