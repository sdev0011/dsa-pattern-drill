# 11. Backtracking

**When you see this:** Generate every valid structure, or search a choice tree you can abandon early.

## The shared shape

```java
void dfs(State s) {
    if (done(s)) { out.add(copy(s)); return; }
    for (Choice c : choices(s)) {
        if (!ok(c, s)) continue;
        apply(c, s);
        dfs(s);
        undo(c, s);
    }
}
```

## Which subpattern?

**Subsets / combinations** when order does not matter: recurse from index i forward. **Permutations** when order matters: a used[] array, and the depth equals n. **Pruned search** when partial choices can be rejected early (queens, sudoku, word search, parentheses).

| Subpattern | Reach for it when |
|---|---|
| [Subsets and combinations](s1_subsets/README.md) | Each element is taken or not, order does not matter, so the recursion starts at index i and only moves forward. |
| [Permutations](s2_perm/README.md) | Every element is used once, and order matters. The recursion depth is n, not a moving start index. |
| [Pruned search](s3_prune/README.md) | The search is exponential unless a partial placement can be rejected. Queens, sudoku, word search, parentheses. |

## Recognition check

> Generate every unique permutation of a multiset. The output must not contain duplicates.

<details><summary>Answer</summary>

Order matters, every element is used once. Sort, then the used-array recursion with the duplicate skip. It is not a subset recursion.

</details>

Work through the subpattern folders in order. Each one has its own README with the template, then four questions.
