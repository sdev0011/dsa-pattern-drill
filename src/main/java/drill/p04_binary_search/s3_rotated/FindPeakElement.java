package drill.p04_binary_search.s3_rotated;

import java.util.*;
import drill.common.*;

/*
 * Find Peak Element  (Medium)
 * Pattern: Binary search  >  Rotated, peak, one-sided
 *
 * PROBLEM
 * Adjacent values are never equal; nums[-1] and nums[n] count as minus infinity. Return the
 * index of any element strictly greater than its neighbours, in O(log n). The tests accept
 * any valid peak.
 *
 * NOTE
 * Any index strictly greater than its neighbors. A rising mid means the peak is to the
 * right. The array may be unsorted; the slope is what is monotonic.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 2, 3, 1}
 *     Output: 2
 *
 *   Example 2
 *     Input:  nums = {1, 2, 1, 3, 5, 6, 4}
 *     Output: 1 or 5 (either peak)
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 1000
 *   - -2^31 <= nums[i] <= 2^31 - 1
 *   - nums[i] != nums[i + 1]
 *
 * Target: O(log n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Two rotations, or an unsorted array that merely has a local peak. The half-selection
 * proof is gone.
 *   Which line of your code breaks?
 */
public class FindPeakElement {
    public int findPeakElement(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
