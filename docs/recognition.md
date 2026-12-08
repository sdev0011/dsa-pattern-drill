# Recognition stems

Daily warm-up. Read a stem, say the pattern in under 20 seconds, then open the answer.

1. Sorted ints. Return the pair of indexes that sums to a target. Extra memory must stay constant.

   <details><summary>Answer</summary>

   **Two pointers.** A hash map is the unsorted Two Sum. The sorted constraint plus constant memory is the opposite-ends pointer.

   </details>

2. Longest substring that contains at most k distinct characters.

   <details><summary>Answer</summary>

   **Sliding window.** Contiguous, and growing the right end only adds information you can undo from the left. That is a shrink window.

   </details>

3. Count subarrays that sum to k. The values can be negative. n is 100,000.

   <details><summary>Answer</summary>

   **Prefix and difference.** Negatives kill the shrink proof. Prefix frequency, query prefix minus k, is the linear answer.

   </details>

4. Packages in a line must ship in order within D days. Minimize the ship capacity.

   <details><summary>Answer</summary>

   **Binary search.** You are not searching an index. Capacity is monotonic: if a capacity works, every larger one works. The check is a greedy day count.

   </details>

5. Meetings are intervals. What is the minimum number of rooms so every meeting is hosted?

   <details><summary>Answer</summary>

   **Intervals.** This is depth, not a merge. A sweep of +1 and -1, or a heap of end times. Merging the intervals answers a different question.

   </details>

6. A linked list may contain a cycle. Return the node where the cycle begins, in constant memory.

   <details><summary>Answer</summary>

   **Linked list.** Fast and slow meet inside the cycle. A second walk from the head at equal speed finds the entrance. A set of nodes is the baseline you should decline.

   </details>

7. For each day, how many days until a strictly warmer temperature? n is 100,000.

   <details><summary>Answer</summary>

   **Monotonic stack and deque.** Next greater element. A stack of indexes in increasing temperature. Each index is pushed and popped once.

   </details>

8. A stream of integers. After each insertion, return the median. Inserts and queries are interleaved, n is large.

   <details><summary>Answer</summary>

   **Heaps.** Two heaps, smaller half in a max-heap, larger half in a min-heap, sizes balanced. Sorting on each query is the baseline.

   </details>

9. Binary tree. The maximum sum of a path that may start and end at any nodes and may bend once.

   <details><summary>Answer</summary>

   **Binary trees.** DFS. The value returned to the parent is a single chain. The bend (left + node + right) is recorded globally and is not returned.

   </details>

10. Courses with prerequisite pairs. Return any valid order, or report that a cycle makes it impossible.

   <details><summary>Answer</summary>

   **Graphs.** Topological order. Kahn's algorithm: indegree zero queue. If the order is shorter than n, the missing nodes are in a cycle.

   </details>

11. Generate every unique permutation of a multiset. The output must not contain duplicates.

   <details><summary>Answer</summary>

   **Backtracking.** Order matters, every element is used once. Sort, then the used-array recursion with the duplicate skip. It is not a subset recursion.

   </details>

12. Houses in a line, you cannot rob two adjacent houses. Maximize the money. Then they put the houses in a circle.

   <details><summary>Answer</summary>

   **Dynamic programming.** Linear take-or-skip. The circle is two linear runs, one excluding each end, not a new state.

   </details>

13. You can jump forward at most a[i] steps from index i. Can you reach the last index, in linear time?

   <details><summary>Answer</summary>

   **Greedy.** One farthest-reach integer. If the index you are on is past that reach, stop. A BFS works and is the same idea with more code.

   </details>

14. You will run thousands of dictionary words against one letter board and must list which words appear as paths.

   <details><summary>Answer</summary>

   **Trie and string match.** One word is plain backtracking. Thousands of words is a trie walked by the same backtracking, so shared prefixes are searched once.

   </details>

15. Every element appears twice except one. Linear time, constant extra memory. Then a variant where the others appear three times.

   <details><summary>Answer</summary>

   **Bits.** Twice is a plain xor. Three times is not; a bit can survive three copies. Count mod 3, or the ones/twos automaton.

   </details>
