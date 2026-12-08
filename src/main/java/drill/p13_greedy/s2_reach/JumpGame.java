package drill.p13_greedy.s2_reach;

import java.util.*;
import drill.common.*;

/*
 * Jump Game  (Medium)
 * Pattern: Greedy  >  Reach, jumps, and gas
 *
 * PROBLEM
 * Start at index 0; nums[i] is the maximum jump from i. Return true if the last index is
 * reachable.
 *
 * NOTE
 * a[i] is the maximum jump length. Can you reach the last index? One reach integer.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {2, 3, 1, 1, 4}
 *     Output: true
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
