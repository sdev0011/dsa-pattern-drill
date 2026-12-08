# 8. Heaps

**When you see this:** Top k, a running median, or a merge of k sorted sequences. The heap size is the constraint, not the input size.

## The shared shape

```java
// A size-k heap stores the winners.
// The top is the worst winner, so it is the first to be evicted.
// k smallest -> max-heap of size k.
// k largest  -> min-heap of size k.
```

## Which subpattern?

**Size-k heap** for the top k or kth largest. **Two heaps** for a running median, or for two sets that must stay balanced. **K-way merge** when you repeatedly need the smallest head among k sorted sequences.

| Subpattern | Reach for it when |
|---|---|
| [Size-k heap](s1_topk/README.md) | You need k extreme elements and you do not need the whole array sorted. |
| [Two heaps](s2_median/README.md) | A running median, or two ordered sets that must stay balanced (affordable projects versus best profit). |
| [K-way merge](s3_kway/README.md) | k sorted lists, or a sorted matrix, and you repeatedly need the next smallest head. |

## Recognition check

> A stream of integers. After each insertion, return the median. Inserts and queries are interleaved, n is large.

<details><summary>Answer</summary>

Two heaps, smaller half in a max-heap, larger half in a min-heap, sizes balanced. Sorting on each query is the baseline.

</details>

Work through the subpattern folders in order. Each one has its own README with the template, then four questions.
