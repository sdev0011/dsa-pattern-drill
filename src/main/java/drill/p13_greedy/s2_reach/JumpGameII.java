package drill.p13_greedy.s2_reach;

import java.util.*;
import drill.common.*;

/*
 * Jump Game II  (Medium)
 * Pattern: Greedy  >  Reach, jumps, and gas
 *
 * PROBLEM
 * Same jumps as Jump Game, and the last index is always reachable. Return the minimum
 * number of jumps needed to get there.
 *
 * nums can have 100,000 elements, so an O(n^2) DP is too slow.
 *
 * HINT
 * Minimum number of jumps. Ranges, not a BFS you allocate, though BFS is the same algorithm
 * in disguise. n can be large; do not DP it in O(n^2).
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {2, 3, 1, 1, 4}
 *     Output: 2
 *     Explanation: Jump from index 0 to index 1, then from index 1 to index 4: 2
 *     jumps.
 *
 *   Example 2
 *     Input:  nums = {2, 3, 0, 1, 4}
 *     Output: 2
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 10^5
 *   - 0 <= nums[i] <= 1000
 *   - the last index is reachable
 *
 * Target: O(n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Jumps have a score you want to maximize, not a count you want to minimize (Jump Game VI).
 * The reach integer is not enough. That is a deque.
 *   Which line of your code breaks?
 */
public class JumpGameII {
    public int jump(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
