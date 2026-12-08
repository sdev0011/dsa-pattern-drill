# 6. Linked list

**Signal.** Pointer rewiring, the middle of a chain, or a cycle. Also an array whose values are the next index.

```java
// Save next BEFORE you overwrite it.
// A dummy node when the head itself might change.
// Fast moves two, slow moves one. They meet iff there is a cycle.
```

## 6.1 Reverse a subchain

- **Signal:** The next pointers of a contiguous run must point the other way. The nodes outside that run stay put.
- **Invariant:** prev is the reversed prefix. cur is the first node not yet reversed. nxt is saved before cur.next changes.
- **Pitfall:** Losing the tail of the list, or off-by-one on a 1-based left/right. Draw four nodes before coding Reverse II.
- **Mutation:** Reverse in groups of k, and leave a trailing short group alone. Count k nodes first; if you cannot, do not reverse that group.

```java
ListNode prev = null, cur = head;
while (cur != null) {
    ListNode nxt = cur.next;
    cur.next = prev;
    prev = cur;
    cur = nxt;
}
return prev; // new head

// Reverse positions left..right, 1-based. Head insertion of the next node.
ListNode dummy = new ListNode(0);
dummy.next = head;
ListNode pre = dummy;
for (int i = 1; i < left; i++) pre = pre.next;
ListNode cur2 = pre.next;
for (int i = 0; i < right - left; i++) {
    ListNode nxt = cur2.next;
    cur2.next = nxt.next;
    nxt.next = pre.next;
    pre.next = nxt;
}
return dummy.next;
```

Trace: `1 → 2 → 3`

| move | state |
|---|---|
| cur=1 | save 2 · 1 → null · prev = 1 |
| cur=2 | save 3 · 2 → 1 · prev = 2 |
| cur=3 | save null · 3 → 2 · prev = 3 |
| return prev | 3 → 2 → 1 |

Drills:

- [Reverse Linked List](../../src/main/java/drill/p06_linked_list/s1_reverse/ReverseLinkedList.java) (Easy): O(n) time, O(1) extra iterative
- [Swap Nodes in Pairs](../../src/main/java/drill/p06_linked_list/s1_reverse/SwapNodesInPairs.java) (Medium): O(n) time, O(1) extra
- [Reverse Linked List II](../../src/main/java/drill/p06_linked_list/s1_reverse/ReverseLinkedListII.java) (Medium): O(n) time, O(1) extra
- [Reverse Nodes in k-Group](../../src/main/java/drill/p06_linked_list/s1_reverse/ReverseNodesInKGroup.java) (Hard): O(n) time, O(1) extra

## 6.2 Fast and slow

- **Signal:** Cycle detection, middle of the list, or an array where a[i] is the next index (a functional graph with one cycle).
- **Invariant:** If a cycle exists, fast gains one step per iteration inside it and must land on slow. The entrance is a second walk from the head at equal speed.
- **Pitfall:** Starting fast one node ahead and treating that as the algorithm. Both start at head. For the array duplicate, indexes and values are off by the problem's 0-vs-1 mapping; write it down.
- **Mutation:** The list can contain a cycle and you need the length of the cycle, not the entrance. After they meet, freeze one pointer and count the lap.

```java
ListNode slow = head, fast = head;
while (fast != null && fast.next != null) {
    slow = slow.next;
    fast = fast.next.next;
    if (slow == fast) {
        ListNode fromHead = head;
        while (fromHead != slow) {
            fromHead = fromHead.next;
            slow = slow.next;
        }
        return fromHead; // entrance; return true if you only needed existence
    }
}
return null;

// Middle: when the loop ends because fast fell off, slow is the middle.
// Odd length: the center node. Even: the second middle, if fast starts at head
// and you stop when fast == null || fast.next == null. Check which middle the prompt wants.

// Duplicate in 1..n stored at indexes 0..n (a[0] unused) or the equivalent
// "index i points to a[i]": the same two phases. The duplicate is the entrance.
```

Trace: `1→2→3→4→5→(back to 3)`

| move | state |
|---|---|
| step 1 | slow 2, fast 3 |
| step 2 | slow 3, fast 5 |
| step 3 | slow 4, fast 4 → meet |
| phase 2 | head 1, slow 4 → (2,5) → (3,3) → entrance 3 |

Drills:

- [Linked List Cycle](../../src/main/java/drill/p06_linked_list/s2_cycle/LinkedListCycle.java) (Easy): O(n) time, O(1) extra
- [Linked List Cycle II](../../src/main/java/drill/p06_linked_list/s2_cycle/LinkedListCycleII.java) (Medium): O(n) time, O(1) extra
- [Middle of the Linked List](../../src/main/java/drill/p06_linked_list/s2_cycle/MiddleOfLinkedList.java) (Easy): O(n) time, O(1) extra
- [Find the Duplicate Number](../../src/main/java/drill/p06_linked_list/s2_cycle/FindTheDuplicateNumber.java) (Medium): O(n) time, O(1) extra

## 6.3 Dummy, merge, split

- **Signal:** The head can change, two sorted lists become one, or you cut the list in half and rejoin it.
- **Invariant:** dummy.next is always the real head. The tail pointer starts at dummy and only ever appends.
- **Pitfall:** Forgetting to terminate the merged tail, so it still points into the leftover cycle of pointers. Set tail.next = null when the construction is done, if the last attach was not already an end.
- **Mutation:** k sorted lists, not two. A dummy merge of two at a time is O(kn). Switch to a size-k heap.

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

Trace: `a = 1→4, b = 2→3→5`

| move | state |
|---|---|
| take | 1 (a) · 2 (b) · 3 (b) · 4 (a) |
| a empty | tail.next = b → 5 |
| return dummy.next | 1→2→3→4→5 |

Drills:

- [Merge Two Sorted Lists](../../src/main/java/drill/p06_linked_list/s3_dummy/MergeTwoSortedLists.java) (Easy): O(n + m) time, O(1) extra
- [Partition List](../../src/main/java/drill/p06_linked_list/s3_dummy/PartitionList.java) (Medium): O(n) time, O(1) extra
- [Reorder List](../../src/main/java/drill/p06_linked_list/s3_dummy/ReorderList.java) (Medium): O(n) time, O(1) extra
- [Add Two Numbers](../../src/main/java/drill/p06_linked_list/s3_dummy/AddTwoNumbers.java) (Medium): O(n + m) time
