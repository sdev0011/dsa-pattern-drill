package drill.p12_dp.s1_linear;

import java.util.*;
import drill.common.*;

/*
 * House Robber II  (Medium)
 * Pattern: Dynamic programming  >  Take or skip
 *
 * PROBLEM
 * Same as House Robber, but the houses stand in a circle: the first and the last house are
 * neighbours too.
 *
 * Return the largest amount you can rob without robbing two neighbours.
 *
 * HINT
 * Houses form a circle. The first and last cannot both be taken. Two linear runs. Do not
 * write a new circular recurrence.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {2, 3, 2}
 *     Output: 3
 *     Explanation: The two 2s are neighbours through the circle, so the best you can
 *     do is the 3 in the middle.
 *
 *   Example 2
 *     Input:  nums = {1, 2, 3, 1}
 *     Output: 4
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 100
 *   - 0 <= nums[i] <= 1000
 *
 * Target: O(n) time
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
public class HouseRobberII {
    public int rob(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
