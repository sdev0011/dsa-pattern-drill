package drill.p12_dp.s1_linear;

import java.util.*;
import drill.common.*;

/*
 * House Robber  (Medium)
 * Pattern: Dynamic programming  >  Take or skip
 *
 * Cannot rob adjacent houses. Max money. Two rolling variables, not an n-array, once the
 * recurrence is clear.
 *
 * CONTRACT
 * nums[i] is the money in house i (in a line). You cannot rob two adjacent houses. Return
 * the maximum.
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
