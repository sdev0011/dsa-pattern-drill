# Linked list > Dummy, merge, split

> **Signal:** The head can change, two sorted lists become one, or you cut the list in half and rejoin it.  
> **Invariant (say this before you code):** dummy.next is always the real head. The tail pointer starts at dummy and only ever appends.

## The idea

Create a fake node, `dummy`, whose `next` will be the real head, and a `tail` pointer that starts at dummy. Append nodes by setting `tail.next = node; tail = node`. At the end, return `dummy.next`. Because the dummy always exists, the "empty result" and "the head changes" cases need no special code.

## When to use it

- Merge two sorted lists, partition a list, add two numbers stored as lists.
- Any construction where the first node of the result is not known in advance.

## Step by step

1. `dummy = new ListNode(0); tail = dummy`.
2. While there is input: pick the node to append, set `tail.next = it`, `tail = it`, advance the input.
3. Attach any leftover input.
4. Terminate the list if needed (`tail.next = null`) and return `dummy.next`.

## Loop condition and pointer moves

- Merge: `while (a != null && b != null)`, then attach whichever list is left.
- Add two numbers: `while (l1 != null || l2 != null || carry != 0)`. The carry alone can create a final node.

## Java template

```java
ListNode merge(ListNode a, ListNode b) {
    ListNode dummy = new ListNode(0), tail = dummy;
    while (a != null && b != null) {
        if (a.val <= b.val) { tail.next = a; a = a.next; }
        else { tail.next = b; b = b.next; }
        tail = tail.next;
    }
    tail.next = (a != null) ? a : b;
    return dummy.next;
}

// Reorder n1,n2,...,nk into n1,nk,n2,nk-1,... :
// slow/fast to the middle, reverse the second half, zip the two halves.
// Partition by value x: two dummies (less, more), then lessTail.next = moreHead.
```

## Worked trace

Input: `a = 1→4, b = 2→3→5`

| Move | State after the move |
|---|---|
| take | 1 (a) · 2 (b) · 3 (b) · 4 (a) |
| a empty | tail.next = b → 5 |
| return dummy.next | 1→2→3→4→5 |

## Common mistakes

- Forgetting to set the last node's `next` to null in Partition, which leaves a cycle.
- Creating new nodes when the task says to reuse them.
- Forgetting to terminate the merged tail, so it still points into the leftover cycle of pointers. Set tail.next = null when the construction is done, if the last attach was not already an end.

## Complexity

O(n + m) time, O(1) extra memory (except when the output itself is new nodes).

## Mutation to practise after the questions

k sorted lists, not two. A dummy merge of two at a time is O(kn). Switch to a size-k heap.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Merge Two Sorted Lists](MergeTwoSortedLists.java) | Easy | Splicing existing nodes, not allocating a new node per value. Dummy tail. | O(n + m) time, O(1) extra |
| 2 | [Partition List](PartitionList.java) | Medium | Nodes less than x come before nodes greater or equal, stable. Two dummy lists, then join. | O(n) time, O(1) extra |
| 3 | [Reorder List](ReorderList.java) | Medium | L0, Ln, L1, Ln-1, ... in place. Middle, reverse the right half, then alternate. Do not use an array unless you are explaining the slow way. | O(n) time, O(1) extra |
| 4 | [Add Two Numbers](AddTwoNumbers.java) | Medium | Digits are stored least-significant first. Add with a carry. The loop must continue while either list remains or the carry is 1. A dummy absorbs a new head. | O(n + m) time |
