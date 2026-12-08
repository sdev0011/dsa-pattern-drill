# Greedy > Sort, then one scan

> **Signal:** Assign, group, or reconstruct by a key that is obvious once the counterexample to the wrong key is in front of you.  
> **Invariant (say this before you code):** After each take, the remaining problem is the same shape, and the take did not block a better later take.

## The idea

A greedy algorithm makes the locally best choice and never reconsiders it. It is correct only when you can argue that the choice never blocks a better future. Usually the argument comes down to a good **sort key**: give the smallest cookie that works to the least greedy child; place tall people first; start each straight at the smallest remaining card.

## When to use it

- Assignment problems (cookies, boats), reconstruct-by-key problems (queue by height).
- Grouping into consecutive runs (hand of straights), scheduling with a cooldown (task scheduler).

## Step by step

1. Write the sort key in words before coding ("height descending, then k ascending").
2. Sort.
3. Scan once, applying the local rule.
4. Check the rule on a small counterexample to a wrong sort key.

## Loop condition and pointer moves

- Two sorted arrays (cookies): one pointer per array; advance the child pointer only when it is satisfied.
- Hand of straights: always start a group at the smallest remaining card (a TreeMap's firstKey).

## Java template

```java
// Cookies: smallest greed gets the smallest cookie that works.
Arrays.sort(g); Arrays.sort(s);
int i = 0;
for (int cookie : s) {
    if (i < g.length && cookie >= g[i]) i++;
}
return i;

// Task scheduler: max frequency f, the frame is (f - 1) * (n + 1) + (how many tasks share frequency f).
// Answer is max(tasks.length, that frame). A heap simulation is the same greedy, slower.
// Queue reconstruction: sort by height desc, then by k asc. Insert each person at index k
// in a list. Taller people are already placed, so index k counts them.
```

## Worked trace

Input: `greed g = [1,2,3], cookies s = [1,1]`

| Move | State after the move |
|---|---|
| cookie 1 | ≥ g[0]=1 → child 0 content · i=1 |
| cookie 1 | < g[1]=2 → wasted · answer 1 |

## Common mistakes

- Picking a sort key because it "feels right" without a counterexample check.
- Using greedy when items have two competing measures (weight and value): that is knapsack DP.
- Sorting by the wrong end (start instead of deadline, height instead of the number of people in front). Write the key in words before calling sort.

## Complexity

O(n log n) for the sort, plus the scan.

## Mutation to practise after the questions

Items have two competing keys that do not share an order (weight and value with a capacity). Greedy by ratio fails. That is knapsack DP.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Assign Cookies](AssignCookies.java) | Easy | Each child gets at most one cookie. Minimize nothing: maximize the number of content children. Sort both arrays. | O(n log n) time |
| 2 | [Queue Reconstruction by Height](QueueReconstructionByHeight.java) | Medium | People are (h, k), k means how many people in front are taller or equal. Sort by height descending, insert at index k. Say why shorter people already in the list do not affect k. | O(n^2) for list insert, or O(n log n) with a tree |
| 3 | [Hand of Straights](HandOfStraights.java) | Medium | Group the hand into consecutive straights of size groupSize. A frequency map, always starting a group at the smallest remaining card. A heap of the keys also works. If you sort a copy of the hand, do not hide an O(n groupSize) scan. | O(n log n) time |
| 4 | [Task Scheduler](TaskScheduler.java) | Medium | Identical tasks need a cooldown n between them. Minimum time, idle slots count. The formula from the max frequency is the answer; a simulation is how you check it. | O(n) time after counting |
