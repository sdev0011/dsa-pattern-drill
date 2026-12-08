package drill.p13_greedy.s2_reach;

import java.util.*;
import drill.common.*;

/*
 * Jump Game  (Medium)
 * Pattern: Greedy  >  Reach, jumps, and gas
 *
 * PROBLEM
 * You start at index 0, and nums[i] is the furthest you can jump forward from index i (you
 * may also jump fewer steps). Return true if you can reach the last index.
 *
 * HINT
 * a[i] is the maximum jump length. Can you reach the last index? One reach integer.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {2, 3, 1, 1, 4}
 *     Output: true
 *     Explanation: Jump 1 step to index 1, then 3 steps to the last index.
 *
 *   Example 2
 *     Input:  nums = {3, 2, 1, 0, 4}
 *     Output: false
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 10^4
 *   - 0 <= nums[i] <= 10^5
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
public class JumpGame {
    public boolean canJump(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
