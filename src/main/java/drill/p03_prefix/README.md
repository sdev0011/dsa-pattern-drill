# 3. Prefix and difference

**When you see this:** Subarray sums, many range queries, or many range updates. Negatives do not break a prefix; they do break a shrink window.

## The shared shape

```java
// prefix[0] = 0; prefix[i + 1] = prefix[i] + a[i]
// sum of [l, r] inclusive = prefix[r + 1] - prefix[l]
// count of prefixes: query (prefix - k) BEFORE inserting prefix
// range add [l, r] by v: diff[l] += v; diff[r + 1] -= v; then prefix-sum the diff
```

## Which subpattern?

Use **prefix + hashmap** to count or find subarrays with a target sum (negatives allowed). Use a **built prefix array** when the array is fixed and you answer many range-sum queries. Use a **difference array** when you apply many range updates and read the result once.

| Subpattern | Reach for it when |
|---|---|
| [Prefix plus hashmap](s1_hash/README.md) | Count or find a subarray whose sum (or sum mod k, or balance of 0 and 1) equals a target. Values may be negative. |
| [Built prefix for queries](s2_range/README.md) | The array is fixed, then you answer many range sums, or a value is the product of everything except itself. |
| [Difference array](s3_diff/README.md) | Many range updates, then one materialization. Or a timeline of +1 at start and -1 after end. |

## Recognition check

> Count subarrays that sum to k. The values can be negative. n is 100,000.

<details><summary>Answer</summary>

Negatives kill the shrink proof. Prefix frequency, query prefix minus k, is the linear answer.

</details>

Work through the subpattern folders in order. Each one has its own README with the template, then four questions.
