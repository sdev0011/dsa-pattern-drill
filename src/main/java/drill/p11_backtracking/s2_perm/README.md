# Backtracking > Permutations

> **Signal:** Every element is used once, and order matters. The recursion depth is n, not a moving start index.  
> **Invariant (say this before you code):** used[i] is true while a[i] is in the path. A duplicate value is skipped when it equals the previous value and that previous value is not currently used (so the duplicates are taken in index order).

## The idea

Order matters, so every position can take any unused element. Keep a `used[]` array. At each depth, try every index i that is not used: mark it, add it to the path, recurse, then unmark and remove. When the path has n elements, record a copy.

For duplicates, sort first, and skip `a[i]` if it equals `a[i - 1]` and `a[i - 1]` is **not** currently used. This forces equal values to be taken in index order, so each distinct permutation is produced once.

## When to use it

- All permutations; permutations without duplicates; all sequences you can spell from tiles.
- All paths in a DAG (choices along edges).

## Step by step

1. If `path.size() == n`: record a copy; return.
2. For i from 0 to n - 1: if `used[i]`, continue. If `i > 0 && a[i] == a[i - 1] && !used[i - 1]`, continue.
3. `used[i] = true; path.add(a[i]); dfs(); path.remove(last); used[i] = false`.

## Loop condition and pointer moves

- The loop starts from 0 every time (not from a start index), because any unused element can come next.
- For "sequences of every length" (tiles), record at every depth, not only at depth n.

## Java template

```java
void perm(int[] a, boolean[] used, List<Integer> path, List<List<Integer>> out) {
    if (path.size() == a.length) {
        out.add(new ArrayList<>(path));
        return;
    }
    for (int i = 0; i < a.length; i++) {
        if (used[i]) continue;
        if (i > 0 && a[i] == a[i - 1] && !used[i - 1]) continue;
        used[i] = true;
        path.add(a[i]);
        perm(a, used, path, out);
        path.remove(path.size() - 1);
        used[i] = false;
    }
}
// a must be sorted before the duplicate rule is valid.
```

## Worked trace

Input: `sorted a = [1, 1, 2]`

| Move | State after the move |
|---|---|
| depth 0, i=0 | take first 1 → [1,1,2], [1,2,1] |
| depth 0, i=1 | a[1]==a[0] and used[0] false → skip |
| depth 0, i=2 | take 2 → [2,1,1] · 3 = 3!/2! |

## Common mistakes

- The duplicate rule with the wrong polarity (`used[i - 1]` instead of `!used[i - 1]`) either duplicates or loses answers.
- Not sorting before the duplicate rule.
- The duplicate skip `used[i - 1]` must be false, not true. The wrong polarity either emits duplicates or emits nothing.

## Complexity

O(n * n!) time.

## Mutation to practise after the questions

You only need the next permutation in lexicographic order, not all of them. That is an in-place pivot swap, not a search tree.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Permutations](Permutations.java) | Medium | All orderings of distinct ints. used[i], depth n. | O(n * n!) time |
| 2 | [Permutations II](PermutationsII.java) | Medium | Input may contain duplicates. Sort, then apply the used[i - 1] skip. Compare your count with n! / (f1! f2! ...) on one case. | O(n * n!) time |
| 3 | [Letter Tile Possibilities](LetterTilePossibilities.java) | Medium | Count distinct sequences you can build from the tiles, of every length, not only full permutations. Record at every depth, and still use the duplicate skip. | O(n!) time |
| 4 | [All Paths From Source to Target](AllPathsFromSourceToTarget.java) | Medium | DAG, edges point forward. Enumerate every path from 0 to n - 1. This is a permutation of choices along edges, not of all nodes. No used-array if the graph is a DAG; the node index only moves forward. | O(paths * length) time |
