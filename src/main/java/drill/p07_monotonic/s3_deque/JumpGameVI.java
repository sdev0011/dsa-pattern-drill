package drill.p07_monotonic.s3_deque;

import java.util.*;
import drill.common.*;

/*
 * Jump Game VI  (Medium)
 * Pattern: Monotonic stack and deque  >  Monotonic deque
 *
 * PROBLEM
 * You start at index 0 of nums. In one move you may jump forward from index i to any index
 * from i + 1 to i + k (staying inside the array).
 *
 * Your score is the sum of nums[j] over every index j you land on, including index 0 and
 * the last index. Return the maximum score you can have when you reach the last index.
 *
 * HINT
 * From i you may jump to i + 1 .. i + k. Maximize score. The best place you can arrive from
 * is the max dp in the last k indexes: a deque of candidates.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, -1, -2, 4, -7, 3}, k = 2
 *     Output: 7
 *     Explanation: Land on indexes 0, 1, 3, 5: 1 - 1 + 4 + 3 = 7.
 *
 *   Example 2
 *     Input:  nums = {10, -5, -2, 4, 0, 3}, k = 3
 *     Output: 17
 *
 * CONSTRAINTS
 *   - 1 <= nums.length, k <= 10^5
 *   - -10^4 <= nums[i] <= 10^4
 *
 * Target: O(n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Window sum at least k with positive values only. A deque is unnecessary; the shrink
 * window is simpler and you should say that.
 *   Which line of your code breaks?
 */
public class JumpGameVI {
    public int maxResult(int[] nums, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
