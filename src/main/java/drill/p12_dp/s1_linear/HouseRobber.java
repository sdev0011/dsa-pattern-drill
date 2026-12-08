package drill.p12_dp.s1_linear;

import java.util.*;
import drill.common.*;

/*
 * House Robber  (Medium)
 * Pattern: Dynamic programming  >  Take or skip
 *
 * PROBLEM
 * Houses stand along a street, and nums[i] is the money in house i. Robbing two adjacent
 * houses sets off an alarm.
 *
 * Return the largest amount you can rob without robbing two neighbours.
 *
 * HINT
 * Cannot rob adjacent houses. Max money. Two rolling variables, not an n-array, once the
 * recurrence is clear.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 2, 3, 1}
 *     Output: 4
 *     Explanation: Rob house 0 (1) and house 2 (3): 4 in total.
 *
 *   Example 2
 *     Input:  nums = {2, 7, 9, 3, 1}
 *     Output: 12
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 100
 *   - 0 <= nums[i] <= 400
 *
 * Target: O(n) time, O(1) extra
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Houses are in a circle. Run the linear robber twice: exclude the last house, exclude the
 * first, take the max. Do not try to add a circular bit to the same array in one pass.
 *   Which line of your code breaks?
 */
public class HouseRobber {
    public int rob(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
