# Heaps > Size-k heap

> **Signal:** You need k extreme elements and you do not need the whole array sorted.  
> **Invariant (say this before you code):** After every insertion, the heap has at most k elements, and they are the k best seen so far. The top is the easiest to kick out.

## The idea

To keep the k **largest** values, use a **min**-heap of size k. Its top is the smallest of your k winners, the "weakest winner". When a new value arrives, add it; if the heap grows past k, remove the top. At the end the heap holds the k largest values, and the top is the kth largest. Use a max-heap for the k smallest.

## When to use it

- "Kth largest", "top k frequent", "k closest points", "kth largest in a stream".
- k is much smaller than n, so O(n log k) beats sorting.

## Step by step

1. k largest: `PriorityQueue<Integer> pq = new PriorityQueue<>()` (a min-heap).
2. For each x: `pq.offer(x); if (pq.size() > k) pq.poll();`
3. The answer is `pq.peek()` (kth largest) or the heap's contents (top k).
4. k smallest: `new PriorityQueue<>(Collections.reverseOrder())`.

## Loop condition and pointer moves

- Offer first, then poll if the size exceeds k. The heap never holds more than k + 1 items.
- For "top k frequent": count with a HashMap, then put entries in the heap ordered by count.

## Java template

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

## Worked trace

Input: `2 smallest of [5, 1, 4, 2], max-heap`

| Move | State after the move |
|---|---|
| 5, 1 | heap {5, 1} |
| 4 | {5,4,1} size 3 → poll 5 → {4,1} |
| 2 | {4,2,1} → poll 4 → {2,1} |

## Common mistakes

- Using a max-heap for the k largest (polling then removes the best value).
- Comparators like `(a, b) -> a - b` can overflow; use `Integer.compare` or `Long.compare`.
- Comparing distances with `Math.sqrt`; compare squared distances.
- Using a max-heap to find the k largest. That keeps the largest at the top, so polling throws away a winner. Flip the comparator.

## Complexity

O(n log k) time, O(k) memory.

## Mutation to practise after the questions

k = n, or you need the elements in fully sorted order of all n. The heap bound becomes n log n, same as sorting, so just sort.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Kth Largest Element in an Array](KthLargestElement.java) | Medium | The kth largest in unsorted input, not the k largest distinct. A size-k min-heap, or quickselect if you can write the partition cleanly. State both bounds. | O(n log k) heap, or O(n) average quickselect |
| 2 | [Top K Frequent Elements](TopKFrequentElements.java) | Medium | Return the k most frequent values. Count, then a size-k heap. A bucket of lists indexed by frequency is O(n) and worth saying out loud. | O(n log k) time |
| 3 | [K Closest Points to Origin](KClosestPointsToOrigin.java) | Medium | k points with smallest Euclidean distance. Compare squared distance so you do not sqrt. Size-k heap, evict the farthest. | O(n log k) time |
| 4 | [Kth Largest in a Stream](KthLargestInStream.java) | Easy | An object that starts with k elements worth of context and then add(val) returns the kth largest so far. The heap lives on the object and never grows past k. | O(log k) per add |
