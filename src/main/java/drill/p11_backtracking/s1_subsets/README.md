# Backtracking > Subsets and combinations

> **Signal:** Each element is taken or not, order does not matter, so the recursion starts at index i and only moves forward.  
> **Invariant (say this before you code):** The path holds the current subset. Recording a copy happens at every node for subsets, or only when the path length is k for combinations.

## The idea

Build answers by making one choice per level of recursion. For subsets, every recursion call records the current path, then tries adding each later element `j >= i` and recurses from `j + 1`. Because you only move forward, [1,2] is produced but [2,1] never is, so there are no duplicate orderings. After the recursive call returns, **undo** the choice (remove the last element) so the path is ready for the next option.

## When to use it

- All subsets, all k-combinations, combination sum.
- "Order doesn't matter" and "choose any number of elements".

## Step by step

1. `dfs(start, path)`: record a copy of path (for subsets) or check the target (for sums or fixed sizes).
2. For j from start to n - 1: (skip duplicates: `if (j > start && a[j] == a[j - 1]) continue;` with a sorted array).
3. `path.add(a[j])`; `dfs(j + 1, path)` (or `dfs(j, path)` if reuse is allowed); `path.remove(path.size() - 1)`.

## Loop condition and pointer moves

- `j + 1`: each element used at most once. `j`: the same element may be reused (combination sum).
- Duplicate skip: `j > start`, not `j > 0`. You skip a value only if it is a second copy **at this level**.
- Prune: stop when the remaining elements cannot fill the path, or the sum already passed the target.

## Java template

```java
void subsets(int i, int[] a, List<Integer> path, List<List<Integer>> out) {
    out.add(new ArrayList<>(path));
    for (int j = i; j < a.length; j++) {
        if (j > i && a[j] == a[j - 1]) continue; // a must be sorted
        path.add(a[j]);
        subsets(j + 1, a, path, out);
        path.remove(path.size() - 1);
    }
}
// Combination sum, reuse allowed: recurse at j, not j + 1.
// Combinations of k out of 1..n: stop when path.size() == k, and do not record on the way down.
```

## Worked trace

Input: `sorted a = [1, 2, 2]`

| Move | State after the move |
|---|---|
| record | [] · [1] · [1,2] · [1,2,2] |
| under [1] | j=2 is a second 2 at the same level → skip |
| record | [2] · [2,2] · then skip the second 2 → 6 subsets |

## Common mistakes

- `out.add(path)` without copying: every stored answer is the same list and ends up empty.
- Forgetting to sort before the duplicate skip.
- Recording the live path list without copying it. The undo then corrupts every stored answer. Sort and skip a duplicate at j > i && a[j] == a[j - 1] before you take it.

## Complexity

O(n * 2^n) for subsets. Combinations: O(k * C(n, k)).

## Mutation to practise after the questions

Order matters. Forward-only indexes will miss permutations. Switch to the used-array template.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Subsets](Subsets.java) | Medium | All subsets of distinct ints. 2^n of them. Copy the path when you record it. | O(n * 2^n) time |
| 2 | [Subsets II](SubsetsII.java) | Medium | The input may contain duplicates. The output must not. Sort, then skip a duplicate that is not the first of its run at this level. | O(n * 2^n) time |
| 3 | [Combinations](Combinations.java) | Medium | All k-subsets of 1..n. Record only when the path length is k. Prune when the remaining numbers cannot fill the path. | O(k * C(n, k)) time |
| 4 | [Combination Sum](CombinationSum.java) | Medium | Candidates may be reused. Same subset shape, but the recursive call starts at j, not j + 1. Sort if you also have to unique the answer (Combination Sum II forbids reuse and has duplicates). | O(2^(t/min)) typical |
