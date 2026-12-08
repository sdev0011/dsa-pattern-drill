# Linked list > Reverse a subchain

> **Signal:** The next pointers of a contiguous run must point the other way. The nodes outside that run stay put.  
> **Invariant (say this before you code):** prev is the reversed prefix. cur is the first node not yet reversed. nxt is saved before cur.next changes.

## The idea

Walk the list with three references: `prev` (the part already reversed), `cur` (the node you are working on) and `nxt` (saved so you don't lose the rest of the list). For each node: save `nxt = cur.next`, point `cur.next = prev`, then advance `prev = cur`, `cur = nxt`. When cur becomes null, prev is the new head.

## When to use it

- Reverse a whole list, a section [left, right], every k nodes, or pairs.
- As a step inside other problems (reorder list, palindrome list).

## Step by step

1. `prev = null`, `cur = head`.
2. While `cur != null`: `nxt = cur.next; cur.next = prev; prev = cur; cur = nxt`.
3. Return prev.
4. For a section, use a **dummy** node and stop at the node just before `left` (the hinge). Then repeatedly move the node after `cur` to the front of the section.

## Loop condition and pointer moves

- The loop runs while `cur != null`: every node is reversed once.
- Save `cur.next` **before** you overwrite it.
- For k-groups, first check that k nodes remain; if not, stop without reversing.

## Java template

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

## Worked trace

Input: `1 → 2 → 3`

| Move | State after the move |
|---|---|
| cur=1 | save 2 · 1 → null · prev = 1 |
| cur=2 | save 3 · 2 → 1 · prev = 2 |
| cur=3 | save null · 3 → 2 · prev = 3 |
| return prev | 3 → 2 → 1 |

## Common mistakes

- Losing the rest of the list because next was not saved.
- Off-by-one with 1-based `left` and `right`. Draw four nodes before coding.
- Forgetting a dummy when the head itself may change.
- Losing the tail of the list, or off-by-one on a 1-based left/right. Draw four nodes before coding Reverse II.

## Complexity

O(n) time, O(1) extra memory (the recursive version uses O(n) stack).

## Mutation to practise after the questions

Reverse in groups of k, and leave a trailing short group alone. Count k nodes first; if you cannot, do not reverse that group.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Reverse Linked List](ReverseLinkedList.java) | Easy | Reverse the whole list iteratively. Then write it recursively and say which one uses O(n) stack. | O(n) time, O(1) extra iterative |
| 2 | [Swap Nodes in Pairs](SwapNodesInPairs.java) | Medium | Swap every two adjacent nodes by rewiring, not by copying values. A dummy makes the head swap ordinary. | O(n) time, O(1) extra |
| 3 | [Reverse Linked List II](ReverseLinkedListII.java) | Medium | Reverse only the segment from position left to right. The node just before left is the hinge. | O(n) time, O(1) extra |
| 4 | [Reverse Nodes in k-Group](ReverseNodesInKGroup.java) | Hard | Reverse each group of k. A remainder shorter than k stays in original order. Count before you rewire. | O(n) time, O(1) extra |
