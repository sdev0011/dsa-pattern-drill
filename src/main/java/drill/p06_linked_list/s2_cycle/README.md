# Linked list > Fast and slow

> **Signal:** Cycle detection, middle of the list, or an array where a[i] is the next index (a functional graph with one cycle).  
> **Invariant (say this before you code):** If a cycle exists, fast gains one step per iteration inside it and must land on slow. The entrance is a second walk from the head at equal speed.

## The idea

Start two pointers at the head: `slow` moves one step at a time, `fast` moves two. If there is no cycle, fast reaches null. If there is a cycle, fast gains one step on slow every move inside the loop, so they must meet.

To find where the cycle **starts**: after they meet, start a new pointer at the head and move it and slow one step at a time. They meet exactly at the cycle's entrance.

## When to use it

- "Does the list have a cycle?", "where does the cycle start?", "find the middle node".
- An array where `a[i]` is the next index to visit (Find the Duplicate Number).

## Step by step

1. `slow = fast = head`.
2. While `fast != null && fast.next != null`: `slow = slow.next; fast = fast.next.next`.
3. If `slow == fast`: there is a cycle. For the entrance: `p = head`; while `p != slow`: move both one step; return p.
4. If the loop ends normally, there is no cycle, and slow is at the middle.

## Loop condition and pointer moves

- `fast != null && fast.next != null` protects both of fast's steps.
- Middle: with this loop, an even-length list gives the **second** middle.

## Java template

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

## Worked trace

Input: `1→2→3→4→5→(back to 3)`

| Move | State after the move |
|---|---|
| step 1 | slow 2, fast 3 |
| step 2 | slow 3, fast 5 |
| step 3 | slow 4, fast 4 → meet |
| phase 2 | head 1, slow 4 → (2,5) → (3,3) → entrance 3 |

## Common mistakes

- Starting fast one node ahead and then misreading which middle you get.
- Using a HashSet when O(1) memory is required.
- For the duplicate-number array, mixing up value and index. Write down "next = nums[i]".
- Starting fast one node ahead and treating that as the algorithm. Both start at head. For the array duplicate, indexes and values are off by the problem's 0-vs-1 mapping; write it down.

## Complexity

O(n) time, O(1) memory.

## Mutation to practise after the questions

The list can contain a cycle and you need the length of the cycle, not the entrance. After they meet, freeze one pointer and count the lap.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Linked List Cycle](LinkedListCycle.java) | Easy | Return whether a cycle exists. Do not use a set. Stop when fast reaches null. | O(n) time, O(1) extra |
| 2 | [Linked List Cycle II](LinkedListCycleII.java) | Medium | Return the node where the cycle begins, or null. Second phase starts at the head, both pointers move one step. | O(n) time, O(1) extra |
| 3 | [Middle of the Linked List](MiddleOfLinkedList.java) | Easy | Return the middle. On an even length, return the second middle. One fast/slow walk, no length count. | O(n) time, O(1) extra |
| 4 | [Find the Duplicate Number](FindTheDuplicateNumber.java) | Medium | Array of n + 1 ints, each in 1..n, one duplicate. O(1) extra memory and do not modify the array. Treat the value as the next index. The duplicate is the cycle entrance. | O(n) time, O(1) extra |
