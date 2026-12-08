# 6. Linked list

**When you see this:** Pointer rewiring, the middle of a chain, or a cycle. Also an array whose values are the next index.

## The shared shape

```java
// Save next BEFORE you overwrite it.
// A dummy node when the head itself might change.
// Fast moves two, slow moves one. They meet iff there is a cycle.
```

## Which subpattern?

**Reverse** when links in a run must point the other way. **Fast and slow** for cycles, the middle node, or an array whose values are "next" indexes. **Dummy, merge, split** when the head may change, or you combine or cut lists.

| Subpattern | Reach for it when |
|---|---|
| [Reverse a subchain](s1_reverse/README.md) | The next pointers of a contiguous run must point the other way. The nodes outside that run stay put. |
| [Fast and slow](s2_cycle/README.md) | Cycle detection, middle of the list, or an array where a[i] is the next index (a functional graph with one cycle). |
| [Dummy, merge, split](s3_dummy/README.md) | The head can change, two sorted lists become one, or you cut the list in half and rejoin it. |

## Recognition check

> A linked list may contain a cycle. Return the node where the cycle begins, in constant memory.

<details><summary>Answer</summary>

Fast and slow meet inside the cycle. A second walk from the head at equal speed finds the entrance. A set of nodes is the baseline you should decline.

</details>

Work through the subpattern folders in order. Each one has its own README with the template, then four questions.
